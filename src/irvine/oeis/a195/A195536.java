package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195536 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(6).
 * @author Gregory Morse
 */
public class A195536 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195536() {
    super(CR.SIX.sqrt(), Component.NUMERATOR);
  }
}
