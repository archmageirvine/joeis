package irvine.oeis.a193;

import irvine.oeis.a008.A008949;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193603 Augmentation of the triangle A008949.  See Comments.
 * @author Gregory Morse
 */
public class A193603 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193603() {
    super(0, new A008949());
  }
}
