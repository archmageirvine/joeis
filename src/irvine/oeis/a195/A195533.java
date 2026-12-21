package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195533 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(5).
 * @author Gregory Morse
 */
public class A195533 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195533() {
    super(CR.FIVE.sqrt(), Component.NUMERATOR);
  }
}
