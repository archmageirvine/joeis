package irvine.oeis.a187;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A187123 Row sums of triangle A187120.
 * @author Gregory Morse
 */
public class A187123 extends RowSumSequence {

  /** Construct the sequence. */
  public A187123() {
    super(3, new A187120());
  }
}
