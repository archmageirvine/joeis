package irvine.oeis.a309;

import irvine.oeis.a000.A000040;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A309770 Numbers that are sums of one or more consecutive primes in more than one way.
 * @author Gregory Morse
 */
public class A309770 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A309770() {
    super(1, new A000040(), 1, k -> k > 1);
  }
}
