package irvine.oeis.a193;

import irvine.oeis.a055.A055248;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193604 Augmentation of the triangle A055248.  See Comments.
 * @author Gregory Morse
 */
public class A193604 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193604() {
    super(0, new A055248());
  }
}
