package irvine.oeis.a126;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A126573 a(n) = sum of terms in n-th row of triangle A126571.
 * @author Gregory Morse
 */
public class A126573 extends RowSumSequence {

  /** Construct the sequence. */
  public A126573() {
    super(1, new A126571());
  }
}
