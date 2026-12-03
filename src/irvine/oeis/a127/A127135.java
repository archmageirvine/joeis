package irvine.oeis.a127;

import irvine.oeis.triangle.ExactTriangleQuotientSequence;

/**
 * A127135 Derived from the central terms (A127134) of triangle A127126; a(n) = A127126(2n,n)/(n+1).
 * @author Gregory Morse
 */
public class A127135 extends ExactTriangleQuotientSequence {

  /** Construct the sequence. */
  public A127135() {
    super(new A127134());
  }
}
