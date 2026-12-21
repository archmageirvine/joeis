package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195532 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(5).
 * @author Gregory Morse
 */
public class A195532 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195532() {
    super(CR.FIVE.sqrt(), Component.DENOMINATOR);
  }
}
