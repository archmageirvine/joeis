package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A276689 Least term in the periodic part of the continued fraction expansion of sqrt(n) or 0 if n is square.
 * @author Gregory Morse
 */
public class A276689 extends LambdaSequence {

  /** Construct the sequence. */
  public A276689() {
    super(0, n -> Z.valueOf(SquareRootPeriod.terms(n).min().orElse(0)));
  }
}
