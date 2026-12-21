package irvine.oeis.a193;

import irvine.oeis.a008.A008292;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193590 Augmentation of the Euler triangle A008292.  See Comments.
 * @author Gregory Morse
 */
public class A193590 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193590() {
    super(0, new A008292());
  }
}
