================================================================================
                               README.txt
================================================================================
Author:               Shreya Siddharth Sasane
Date:                 22-07-2025

--------------------------------------------------------------------------------
Project Overview
--------------------------------------------------------------------------------
This project contains two Java programs:

1. **Marvellous Packer**  
   Reads all files from a given directory and packs them into a single packed 
   file. Each file is preceded by a 100-byte header containing the file name 
   and file size.

2. **Marvellous Unpacker**  
   Reads the packed file created by the packer, extracts each file using its 
   metadata header, and reconstructs the original files.

--------------------------------------------------------------------------------
Dependencies
--------------------------------------------------------------------------------
- Java Development Kit (JDK) 8 or higher
- Standard Java libraries:
  - `java.util` (for Scanner input)
  - `java.io` (for file handling and streams)

--------------------------------------------------------------------------------
Function Descriptions
--------------------------------------------------------------------------------

**MarvellousPacker Class**

- `MarvellousPacker(String packFileName, String dirName)`  
  Constructor initializes the packed file name and source directory.

- `void PackingActivity()`  
  Packs all files from the directory into a single packed file.  
  Creates a 100-byte header per file and appends file content.

**program467 Class**

- Contains `main` method to receive user input and launch packing.

---

**MarvellousUnpacker Class**

- `MarvellousUnpacker(String packedFileName)`  
  Constructor initializes the unpacker with the packed file name.

- `void UnpackingActivity()`  
  Reads packed file, extracts headers and file contents, and recreates 
  original files.

**program477 Class**

- Contains `main` method to receive user input and launch unpacking.

--------------------------------------------------------------------------------
Key Features
--------------------------------------------------------------------------------
- Combines multiple files into a single packed file with metadata headers.
- Uses fixed-size (100-byte) headers for consistent file extraction.
- Simple command-line interface.
- Displays detailed progress and summary reports.
- Validates directory and packed file existence.
- Supports packing and unpacking of any file types.
- Basic error handling to prevent crashes during file operations.

--------------------------------------------------------------------------------
Additional Information
--------------------------------------------------------------------------------
- Packed/unpacked files are relative to the current working directory unless 
  absolute paths are provided.
- Unpacking will overwrite existing files without confirmation.
- Only use the unpacker on packed files created by this packer.
- Exception handling is minimal; enhance for production-level robustness.
- Demonstrates core file I/O, string manipulation, and binary data handling 
  in Java.

--------------------------------------------------------------------------------
Contact
--------------------------------------------------------------------------------
For questions or support, contact:  
Shreya Siddharth Sasane

================================================================================
