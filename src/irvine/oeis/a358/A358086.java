package irvine.oeis.a358;

import irvine.oeis.PositionInventory;

/**
 * A358086 Inventory of positions ordered by odd parts of terms, as an irregular table; the first row contains 1, subsequent rows contains the 1-based positions of terms with odd part 1, followed by positions of terms with odd part 3, 5, etc. in prior rows flattened.
 * subsequent rows contains the 1-based positions of terms with odd part 1, followed by positions of terms with odd
 * part 3, 5, etc. in prior rows flattened.
 * @author Gregory Morse
 */
public class A358086 extends PositionInventory {

  /** Construct the sequence. */
  public A358086() {
    super(Mode.ODD_PART);
  }
}
