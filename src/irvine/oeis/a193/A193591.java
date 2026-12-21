package irvine.oeis.a193;

import irvine.oeis.a026.A026820;
import irvine.oeis.triangle.AugmentedTriangle;

/**
 * A193591 Augmentation of the Euler partition triangle A026820.  See Comments.
 * @author Gregory Morse
 */
public class A193591 extends AugmentedTriangle {

  /** Construct the sequence. */
  public A193591() {
    super(0, new A026820());
  }
}
