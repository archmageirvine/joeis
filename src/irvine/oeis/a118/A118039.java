package irvine.oeis.a118;

import irvine.oeis.triangle.ExactTriangleQuotientSequence;

/**
 * A118039 n-th central term of triangle A118032 divided by n+1 for n&gt;=0, where the matrix square of A118032 forms a diagonal bisection of A118032.
 * forms a diagonal bisection of A118032.
 * @author Gregory Morse
 */
public class A118039 extends ExactTriangleQuotientSequence {

  /** Construct the sequence. */
  public A118039() {
    super(new A118038());
  }
}
