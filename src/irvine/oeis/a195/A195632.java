package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195632 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(2/3).
 * @author Gregory Morse
 */
public class A195632 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195632() {
    super(CR.TWO.divide(3).sqrt(), Component.NUMERATOR);
  }
}
