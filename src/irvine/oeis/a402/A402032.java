package irvine.oeis.a402;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A402032 Row sums of the triangle A402031.
 * @author Gregory Morse
 */
public class A402032 extends RowSumSequence {

  /** Construct the sequence. */
  public A402032() {
    super(0, new A402031());
  }
}
