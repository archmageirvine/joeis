package irvine.oeis.a193;

import irvine.oeis.a058.A058071;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193595 Augmentation of the Fibonacci triangle A058071.  See Comments.
 * @author Gregory Morse
 */
public class A193595 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193595() {
    super(0, new A058071());
  }
}
