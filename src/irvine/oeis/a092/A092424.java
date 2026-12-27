package irvine.oeis.a092;

import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A092424 Antidiagonal sums of triangle A092422, which is generated from the even-numbered Fibonacci polynomials (A011973).
 * @author Gregory Morse
 */
public class A092424 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A092424() {
    super(0, new A092422());
  }
}
