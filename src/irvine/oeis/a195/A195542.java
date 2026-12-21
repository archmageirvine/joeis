package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195542 Numerators b(n) of Pythagorean approximations b(n)/a(n) to e.
 * @author Gregory Morse
 */
public class A195542 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195542() {
    super(CR.E, Component.NUMERATOR);
  }
}
