package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195634 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(3/4).
 * @author Gregory Morse
 */
public class A195634 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195634() {
    super(CR.THREE.divide(4).sqrt(), Component.DENOMINATOR);
  }
}
