# Musical Instrument Store

## Purpose of this application
As a passionate guitar player, I love to visit and try out the new guitars in my local musical instrument store. Therefore, I wanted to design a program that allows store owers to run their business more efficiently. **This application creates a digital musical instrument store that allows user to store and sell different instruments. Using this application allows store owers to keep track of their transaction records.**

## User Stories
- As a user, I want to be able to add an instrument to my store
- As a user, I want to be able to view the list of instruments my store
- As a user, I want to be able to mark an instrument as "discounted" in my store
- As a user, I want to be able to remove (sell) an instrument from my store
- As a user, I want to be able to see the name of the sold and available instruments in my store
- As a user, I want to be able to save my instrument shop to file (if I so choose)
- As a user, I want to be able to be able to load my instrument shop from file (if I so choose)

## Instructions for End User

### Viewing Instruments
- You can view the panel that displays the instruments that have already been added to the store by clicking on the "View Available" tab in the application window.
- You can see the statistics and visual representation of your inventory by navigating to the "Statistics" tab, which shows available, sold, and total instruments in a bar graph.

### Adding Instruments
- You can add a new instrument to your store by going to the "Add Instrument" tab, filling in the instrument details (name, type, price), and clicking the "Add Instrument" button.

### Managing Inventory
- You can apply discounts to instruments by selecting an instrument from the list in the "Apply Discount" tab, entering a discount percentage, and clicking "Apply Discount".
- You can sell an instrument by selecting it in the "Sell Instrument" tab and clicking the "Sell Instrument" button, which will move it to the sold inventory.
- You can view all sold instruments by clicking on the "View Sold" tab.

### Visual Components
- You can locate my visual component by looking at the "Statistics" tab, which displays a bar graph showing the count of available, sold, and total instruments in your store.
- The graph updates automatically whenever you add or sell an instrument.

### Data Persistence
- You can save the state of my application by clicking the "Save Store" button in the "File Operations" tab. This will save all your current inventory and sales data to a file.
- You can reload the state of my application by clicking the "Load Store" button in the "File Operations" tab and selecting a previously saved store file.

## Phase 4: Task 2
=== Event Log ===
---
Thu Nov 27 15:43:51 PST 2025
Instrument added to store: Fender
---
Thu Nov 27 15:44:06 PST 2025
Instrument added to store: Yamaha
---
Thu Nov 27 15:44:20 PST 2025
Discount applied to Fender: 30.0%
---
Thu Nov 27 15:44:30 PST 2025
Instrument sold: Fender
---
=== End of Event Log ===
---