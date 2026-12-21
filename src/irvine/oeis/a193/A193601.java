package irvine.oeis.a193;

import irvine.oeis.a062.A062344;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193601 Augmentation of the triangle A062344.  See Comments.
 * @author Gregory Morse
 */
public class A193601 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193601() {
    super(0, new A062344());
  }
}
