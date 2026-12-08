package irvine.oeis.a358;

import irvine.oeis.PositionInventory;

/**
 * A358085 Inventory of positions ordered by binary lengths of terms, as an irregular table; the first row contains 1, subsequent rows contains the 1-based positions of terms with binary length 1, followed by positions of terms with binary length 2, 3, etc. in prior rows flattened.
 * 1, subsequent rows contains the 1-based positions of terms with binary length 1, followed by positions of terms
 * with binary length 2, 3, etc. in prior rows flattened.
 * @author Gregory Morse
 */
public class A358085 extends PositionInventory {

  /** Construct the sequence. */
  public A358085() {
    super(Mode.BINARY_LENGTH);
  }
}
