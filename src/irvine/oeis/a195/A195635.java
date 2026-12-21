package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195635 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(3/4).
 * @author Gregory Morse
 */
public class A195635 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195635() {
    super(CR.THREE.divide(4).sqrt(), Component.NUMERATOR);
  }
}
