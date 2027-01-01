package irvine.oeis.a117;

import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A117145 Triangle read by rows: T(n,k) is the number of partitions of n into parts of the form 2^j-1, j=1,2,... and having k parts (n&gt;=0, 0&lt;=k&lt;=n). Partitions into parts of the form 2^j-1, j=1,2,... are called s-partitions.
 * @author Gregory Morse
 */
public class A117145 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A117145() {
    super(k -> (k & (k + 1)) == 0, false, true);
  }
}
