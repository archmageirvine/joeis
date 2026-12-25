package irvine.oeis.a246;

import irvine.oeis.triangle.FareyRowCells;

/**
 * A246064 A variation of the Farey sequence read by rows; the row of order n is defined by the greatest whole numbers less than or equal to the values generated when the numerators of the Farey sequence (order n) are replaced by n itself.
 * @author Gregory Morse
 */
public class A246064 extends FareyRowCells {
  /** Construct the sequence. */
  public A246064() {
    super(3);
  }
}
