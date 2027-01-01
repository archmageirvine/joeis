package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.oeis.DivisorSumFilter;

/**
 * A094889 Odd nonunitary abundant numbers.
 * @author Gregory Morse
 */
public class A094889 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A094889() {
    super(Type.ORDINARY, 2);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sum - Functions.USIGMA1.l(n) > n;
  }
}
