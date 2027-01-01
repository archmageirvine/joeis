package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.DivisorSumFilter;

/**
 * A348627 Numbers that are both exponential and nonexponential abundant numbers.
 * @author Gregory Morse
 */
public class A348627 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A348627() {
    super(Type.EXPONENTIAL, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && Functions.SIGMA1.l(n) - sum > n;
  }
}
