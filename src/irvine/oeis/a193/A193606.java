package irvine.oeis.a193;

import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193606 Augmentation of the triangle A193605.  See Comments.
 * @author Gregory Morse
 */
public class A193606 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193606() {
    super(0, new A193605());
  }
}
