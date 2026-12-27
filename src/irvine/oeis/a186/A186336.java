package irvine.oeis.a186;

import irvine.oeis.a001.A001358;
import irvine.oeis.recur.ConsecutiveSupportSums;

/**
 * A186336 Number of ways of representing n as the sum of one or more consecutive semiprimes.
 * @author Gregory Morse
 */
public class A186336 extends ConsecutiveSupportSums {

  /** Construct the sequence. */
  public A186336() {
    super(0, A001358::new);
  }
}
