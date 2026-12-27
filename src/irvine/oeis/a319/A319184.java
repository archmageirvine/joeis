package irvine.oeis.a319;

import irvine.oeis.a000.A000326;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A319184 Numbers that are sums of consecutive pentagonal numbers.
 * @author Gregory Morse
 */
public class A319184 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A319184() {
    super(1, new A000326(), 1, k -> k > 0);
  }
}
