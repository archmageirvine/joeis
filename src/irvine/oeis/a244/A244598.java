package irvine.oeis.a244;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A244598 Integers n such that for every k &gt; 0, n*10^k-1 has a divisor in the set { 11, 73, 101, 137 }.
 * @author Gregory Morse
 */
public class A244598 extends LinearRecurrence {

  /** Construct the sequence. */
  public A244598() {
    super(1, new long[] {-1, 1, 0, 0, 0, 0, 0, 0, 1}, new long[] {152206, 1522060, 4109489, 4459665, 6001522, 7761557, 9489041, 10948904, 11263317});
  }
}
