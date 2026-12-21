package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195548 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 1/2.
 * @author Gregory Morse
 */
public class A195548 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195548() {
    super(CR.HALF, Component.NUMERATOR);
  }
}
