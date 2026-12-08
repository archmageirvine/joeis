package irvine.oeis.a358;

import irvine.oeis.PositionInventory;

/**
 * A358090 Partial inventory of positions as an irregular table; rows 1 and 2 contain 1, for n &gt; 2, row n contains the 1-based positions of 1's, followed by the positions of 2's, 3's, etc. in rows n-2 and n-1 flattened.
 * contains the 1-based positions of 1's, followed by the positions of 2's, 3's, etc. in rows n-2 and n-1 flattened.
 * @author Gregory Morse
 */
public class A358090 extends PositionInventory {

  /** Construct the sequence. */
  public A358090() {
    super(Mode.FORWARD);
  }
}
