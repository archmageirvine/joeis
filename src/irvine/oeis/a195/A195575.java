package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195575 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 2/5.
 * @author Gregory Morse
 */
public class A195575 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195575() {
    super(CR.TWO.divide(5), Component.NUMERATOR);
  }
}
