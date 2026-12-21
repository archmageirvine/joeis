package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195577 Denominators a(n) of Pythagorean approximations b(n)/a(n) to 3/5.
 * @author Gregory Morse
 */
public class A195577 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195577() {
    super(CR.THREE.divide(5), Component.DENOMINATOR);
  }
}
