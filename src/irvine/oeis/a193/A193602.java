package irvine.oeis.a193;

import irvine.oeis.a122.A122366;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193602 Augmentation of the triangle A122366.  See Comments.
 * @author Gregory Morse
 */
public class A193602 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193602() {
    super(0, new A122366());
  }
}
