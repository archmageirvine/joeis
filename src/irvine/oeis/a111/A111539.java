package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111539 Row sums of triangle A111536.
 * @author Gregory Morse
 */
public class A111539 extends RowSumSequence {

  /** Construct the sequence. */
  public A111539() {
    super(0, new A111536());
  }
}
