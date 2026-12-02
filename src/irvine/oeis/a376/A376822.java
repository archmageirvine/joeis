package irvine.oeis.a376;

import irvine.oeis.a179.A179043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A376822 Number of colorings of a toroidal n X n grid using exactly two colors under translational symmetry.
 * @author Gregory Morse
 */
public class A376822 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A376822() {
    super(1, new A179043().skip(1), u -> u.subtract(2));
  }
}
