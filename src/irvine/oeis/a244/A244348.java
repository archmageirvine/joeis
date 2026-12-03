package irvine.oeis.a244;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A244348 Integers n such that for every integer k&gt;0, n*10^k+1 has a divisor in the set { 11, 73, 101, 137 }.
 * @author Gregory Morse
 */
public class A244348 extends LinearRecurrence {

  /** Construct the sequence. */
  public A244348() {
    super(1, new long[] {-1, 1, 0, 0, 0, 0, 0, 0, 1}, new long[] {162207, 1622070, 3349554, 5109589, 6651446, 7001622, 9589051, 10958905, 11273318});
  }
}
