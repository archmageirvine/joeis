package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195626 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(1/2).
 * @author Gregory Morse
 */
public class A195626 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195626() {
    super(CR.HALF.sqrt(), Component.NUMERATOR);
  }
}
