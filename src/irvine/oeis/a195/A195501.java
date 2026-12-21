package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195501 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(2).
 * @author Gregory Morse
 */
public class A195501 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195501() {
    super(CR.SQRT2, Component.NUMERATOR);
  }
}
