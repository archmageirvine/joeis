package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195680 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(12).
 * @author Gregory Morse
 */
public class A195680 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195680() {
    super(CR.valueOf(12).sqrt(), Component.DENOMINATOR);
  }
}
