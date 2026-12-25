package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A202650 Number of ways to write n = p + p(k) + p(m) with 0 &lt; k &lt;= m, where p is a prime and p(.) is the partition function (A000041).
 * @author Gregory Morse
 */
public class A202650 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A202650() {
    super(1, n -> n, k -> Functions.PARTITIONS.z(k + 1L),
      k -> Functions.PARTITIONS.z(k + 1L), n -> 1, 1, false,
      null, true, null);
  }
}
