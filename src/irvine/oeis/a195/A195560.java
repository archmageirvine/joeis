package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195560 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 2/3.
 * @author Gregory Morse
 */
public class A195560 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195560() {
    super(CR.TWO.divide(3), Component.NUMERATOR);
  }
}
