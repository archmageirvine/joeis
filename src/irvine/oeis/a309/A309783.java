package irvine.oeis.a309;

import irvine.oeis.a000.A000217;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A309783 Numbers that are sums of one or more consecutive positive triangular numbers in more than one way.
 * @author Gregory Morse
 */
public class A309783 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A309783() {
    super(1, new A000217().skip(1), 1, k -> k > 1);
  }
}
