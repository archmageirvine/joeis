package irvine.oeis.a193;

import irvine.oeis.a009.A009766;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193560 Augmentation of the Catalan triangle, A009766.  See Comments.
 * @author Gregory Morse
 */
public class A193560 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193560() {
    super(0, new A009766());
  }
}
