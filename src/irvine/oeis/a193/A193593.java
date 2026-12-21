package irvine.oeis.a193;

import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193593 Augmentation of the triangle A193592.  See Comments.
 * @author Gregory Morse
 */
public class A193593 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193593() {
    super(0, new A193592());
  }
}
