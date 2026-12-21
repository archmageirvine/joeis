package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195551 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 3/2.
 * @author Gregory Morse
 */
public class A195551 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195551() {
    super(CR.THREE.divide(2), Component.NUMERATOR);
  }
}
