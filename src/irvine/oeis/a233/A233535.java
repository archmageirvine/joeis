package irvine.oeis.a233;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A233535 Row sums of triangle A233530.
 * @author Gregory Morse
 */
public class A233535 extends RowSumSequence {

  /** Construct the sequence. */
  public A233535() {
    super(1, new A233530());
  }
}
