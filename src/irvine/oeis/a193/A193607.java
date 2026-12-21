package irvine.oeis.a193;

import irvine.oeis.a054.A054142;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193607 Augmentation of the triangle A054142 (even-indexed rows of A011973). See Comments.
 * @author Gregory Morse
 */
public class A193607 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193607() {
    super(0, new A054142());
  }
}
