package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.DivisorSumFilter;

/**
 * A348275 Odd noninfinitary abundant numbers: the odd terms of A348274.
 * @author Gregory Morse
 */
public class A348275 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A348275() {
    super(Type.ORDINARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sum - Functions.INFINITARY_SIGMA1.l(n) > 2 * n;
  }
}
