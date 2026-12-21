package irvine.oeis.a193;

import irvine.oeis.a074.A074909;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193630 Augmentation of the triangle A074909.  See Comments.
 * @author Gregory Morse
 */
public class A193630 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193630() {
    super(0, new A074909());
  }
}
