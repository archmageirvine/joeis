package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195578 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 3/5.
 * @author Gregory Morse
 */
public class A195578 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195578() {
    super(CR.THREE.divide(5), Component.NUMERATOR);
  }
}
