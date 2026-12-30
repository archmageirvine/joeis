package irvine.oeis.a152;

import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A152140 Triangle read by rows: T(n,k) (n&gt;=0, 0&lt;=k&lt;=n) = number of partitions of n into k odd parts.
 * @author Gregory Morse
 */
public class A152140 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A152140() {
    super(k -> (k & 1) == 1, false, true);
  }
}
