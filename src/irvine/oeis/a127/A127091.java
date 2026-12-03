package irvine.oeis.a127;

import irvine.oeis.triangle.ExactTriangleQuotientSequence;

/**
 * A127091 Derived from central terms (A127090) of triangle A127082; a(n) = A127090(n)/(n+1).
 * @author Gregory Morse
 */
public class A127091 extends ExactTriangleQuotientSequence {

  /** Construct the sequence. */
  public A127091() {
    super(new A127090());
  }
}
