package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195538 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(8).
 * @author Gregory Morse
 */
public class A195538 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195538() {
    super(CR.EIGHT.sqrt(), Component.DENOMINATOR);
  }
}
