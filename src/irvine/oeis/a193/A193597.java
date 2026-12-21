package irvine.oeis.a193;

import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193597 Augmentation of the triangle A193596.  See Comments.
 * @author Gregory Morse
 */
public class A193597 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193597() {
    super(0, new A193596());
  }
}
