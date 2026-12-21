package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195688 Numerators b(n) of Pythagorean approximations b(n)/a(n) to (1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195688 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195688() {
    super(CR.PHI, Component.NUMERATOR);
  }
}
