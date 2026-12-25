package irvine.oeis.a092;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A092423 Row sums of triangle A092422, which is generated from the even-numbered Fibonacci polynomials (A011973).
 * @author Gregory Morse
 */
public class A092423 extends RowSumSequence {
  /** Construct the sequence. */
  public A092423() {
    super(0, new A092422());
  }
}
