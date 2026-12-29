package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A088007 Numbers n such that abs(sigma(n) - 2n) &lt;= sqrt(n).
 * @author Sean A. Irvine
 */
public class A088007 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A088007() {
    super(1, k -> Functions.SIGMA1.z(k).subtract(2 * k).square().compareTo(k) <= 0);
  }
}

