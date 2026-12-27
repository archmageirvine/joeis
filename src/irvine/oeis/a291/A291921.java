package irvine.oeis.a291;

import irvine.oeis.a000.A000040;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A291921 Numbers that are the sum of (at least two) consecutive primes in exactly three ways.
 * @author Gregory Morse
 */
public class A291921 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A291921() {
    super(1, new A000040(), 2, k -> k == 3);
  }
}
