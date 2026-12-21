package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195539 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(8).
 * @author Gregory Morse
 */
public class A195539 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195539() {
    super(CR.EIGHT.sqrt(), Component.NUMERATOR);
  }
}
