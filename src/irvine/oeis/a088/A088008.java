package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A088008 Solutions to sigma(x) - 2x &lt;= x^(1/3), both even and odd. Abundance-radius = abs(sigma(n)-2n) does not exceed 3rd root of n.
 * @author Sean A. Irvine
 */
public class A088008 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088008() {
    super(1, k -> Functions.SIGMA1.z(k).subtract(2 * k).abs().pow(3).compareTo(k) <= 0);
  }
}

