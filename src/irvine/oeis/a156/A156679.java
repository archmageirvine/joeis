package irvine.oeis.a156;

import irvine.oeis.RationalPythagoreanTriplesSequence;

/**
 * A156679 Consider primitive Pythagorean triangles (A^2 + B^2 = C^2, gcd (A, B) = 1, A &lt; B&lt;C); sequence gives values of C, sorted to correspond to increasing A (A020884(n)).
 * @author Gregory Morse
 */
public class A156679 extends RationalPythagoreanTriplesSequence {

  /** Construct the sequence. */
  public A156679() {
    super(1, 0, 1, true, 2);
  }
}
