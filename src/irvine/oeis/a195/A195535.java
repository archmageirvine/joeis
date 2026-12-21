package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195535 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(6).
 * @author Gregory Morse
 */
public class A195535 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195535() {
    super(CR.SIX.sqrt(), Component.DENOMINATOR);
  }
}
