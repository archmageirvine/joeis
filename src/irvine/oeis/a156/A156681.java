package irvine.oeis.a156;

import irvine.oeis.RationalPythagoreanTriplesSequence;

/**
 * A156681 Consider all Pythagorean triangles A^2 + B^2 = C^2 with A &lt; B &lt; C; sequence gives values of B, sorted to correspond to increasing A (A009004).
 * @author Gregory Morse
 */
public class A156681 extends RationalPythagoreanTriplesSequence {

  /** Construct the sequence. */
  public A156681() {
    super(1, 0, 1, false, 1);
  }
}
