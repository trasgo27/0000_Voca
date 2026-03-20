To visualize the geometric figures (rectangles, diamonds, cylinders) and arrows inside [002_Flowcharts.md](cci:7://file:///d:/00_Repos/0000_Voca/0314/002_Flowcharts.md:0:0-0:0), you need a **Mermaid-compatible renderer**. The document currently uses **Mermaid.js** syntax, which is the industry standard for "Diagrams as Code."

Here is how you can see them and how you can customize the shapes:

### 1. How to View the Rendered Diagrams
*   **In VS Code**: Open the file and press `Ctrl + Shift + V` (or click the **"Open Preview to the Side"** icon in the top right). If the shapes don't appear, install the extension: **"Markdown Preview Mermaid Support"**.
*   **On GitHub/GitLab**: The diagrams will render automatically when you view the file in the repository.
*   **Online**: You can copy the code within the ` ```mermaid ` blocks and paste it into the [Mermaid Live Editor](https://mermaid.live/).

---

### 2. Syntax for Geometric Figures
In the diagrams I created, I used specific brackets to define the shapes. You can modify them to change the visualization:

| Shape | Mermaid Syntax | Result |
| :--- | :--- | :--- |
| **Rectangle** | `Node[Text]` | Standard Process |
| **Rounded** | `Node(Text)` | Rounded Process |
| **Stadium** | `Node([Text])` | **Start / End** |
| **Cylinder** | `Node[(DB)]` | **Database** |
| **Diamond** | `Node{Text}` | **Decision (Yes/No)** |
| **Circle** | `Node((Text))` | Connection Point |

---

### 3. Syntax for Arrows and Connectors
You can change the style of the arrows to represent different types of logic:

*   **Standard Arrow**: `A --> B`
*   **No Arrowhead**: `A --- B`
*   **Dashed Arrow**: `A -.-> B` (Good for secondary logic)
*   **Thick Arrow**: `A ==> B` (Good for critical paths)
*   **Text on Arrow**: `A -- "Yes" --> B`

### Example modification for your document:
If you want the **Logout** button to look like a circle and the **Database** to look like a cylinder, you would change the lines in [002_Flowcharts.md](cci:7://file:///d:/00_Repos/0000_Voca/0314/002_Flowcharts.md:0:0-0:0) like this:

```mermaid
graph TD
    Menu[Menu Screen]
    Logout((Logout))
    DB[(Google Cloud DB)]
    
    Menu --> Logout
    Logout -.-> DB
```

**Expert Tip:** Using the "Stadium" shape `([ ])` for Start/End points and "Diamonds" `{ }` for Decisions makes flowcharts significantly more professional and easier for developers to read at a glance.