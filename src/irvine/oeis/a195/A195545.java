package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195545 Numerators b(n) of Pythagorean approximations b(n)/a(n) to Pi.
 * @author Gregory Morse
 */
public class A195545 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195545() {
    super(CR.PI, Component.NUMERATOR);
  }
}
