package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105622 Row sums of triangle A105620.
 * @author Gregory Morse
 */
public class A105622 extends RowSumSequence {

  /** Construct the sequence. */
  public A105622() {
    super(0, new A105620());
  }
}
