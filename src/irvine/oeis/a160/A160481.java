package irvine.oeis.a160;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A160481 Row sums of the Beta triangle A160480.
 * @author Gregory Morse
 */
public class A160481 extends RowSumSequence {

  /** Construct the sequence. */
  public A160481() {
    super(2, new A160480());
  }
}
