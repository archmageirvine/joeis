package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A402782 Decimal expansion of Sum_{k&gt;=1} exp(-k) * sigma(k)/k, where sigma(k) = A000203(k) is the sum of divisors of k.
 * @author Gregory Morse
 */
public class A402782 extends RapidRealSum {

  /** Construct the sequence. */
  public A402782() {
    super(0, 1, false,
      k -> CR.valueOf(-k).exp().multiply(Functions.SIGMA1.z(k)).divide(k));
  }
}
