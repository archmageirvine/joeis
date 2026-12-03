package irvine.oeis.a123;

import irvine.oeis.triangle.ExactTriangleQuotientSequence;

/**
 * A123312 a(n) = A123311(n)/(n+1), where A123311 forms the central terms of triangle A123305.
 * @author Gregory Morse
 */
public class A123312 extends ExactTriangleQuotientSequence {

  /** Construct the sequence. */
  public A123312() {
    super(new A123311());
  }
}
