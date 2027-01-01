package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.DivisorSumFilter;

/**
 * A348523 Numbers that are both infinitary and noninfinitary abundant numbers.
 * @author Gregory Morse
 */
public class A348523 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A348523() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 3 * n && sum - Functions.INFINITARY_SIGMA1.l(n) > 2 * n && Functions.INFINITARY_SIGMA1.l(n) > n;
  }
}
