package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195631 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(2/3).
 * @author Gregory Morse
 */
public class A195631 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195631() {
    super(CR.TWO.divide(3).sqrt(), Component.DENOMINATOR);
  }
}
