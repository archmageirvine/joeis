package irvine.oeis.a204;

import irvine.oeis.DivisorSumFilter;

/**
 * A204826 Deficient numbers with odd sum of divisors.
 * @author Gregory Morse
 */
public class A204826 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A204826() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum < 2 * n && (sum & 1) != 0;
  }
}
