package irvine.oeis.a338;

import irvine.oeis.a000.A000040;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A338446 Numbers that are sums of consecutive odd primes.
 * @author Gregory Morse
 */
public class A338446 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A338446() {
    super(1, new A000040().skip(1), 1, k -> k > 0);
  }
}
