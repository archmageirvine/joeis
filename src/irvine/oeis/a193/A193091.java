package irvine.oeis.a193;

import irvine.oeis.a158.A158405;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193091 Augmentation of the triangular array A158405. See Comments.
 * @author Gregory Morse
 */
public class A193091 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193091() {
    super(0, new A158405());
  }
}
