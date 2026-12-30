package irvine.oeis.a137;

import irvine.oeis.a083.A083648;
import irvine.oeis.cons.GuardedContinuedFractionSequence;

/**
 * A137420 Continued fraction expansion of Sum_{n=1..infinity} (-1)^(n+1)/n^n = Integral_{x=0..1} x^(x) dx.
 * @author Gregory Morse
 */
public class A137420 extends GuardedContinuedFractionSequence {

  /** Construct the sequence. */
  public A137420() {
    super(0, new A083648().getCR());
  }
}
