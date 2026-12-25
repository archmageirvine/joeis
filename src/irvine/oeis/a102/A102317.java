package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102317 Row sums of triangle A102316.
 * @author Gregory Morse
 */
public class A102317 extends RowSumSequence {

  /** Construct the sequence. */
  public A102317() {
    super(0, new A102316());
  }
}
