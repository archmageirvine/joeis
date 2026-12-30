package irvine.oeis.a358;

import irvine.oeis.triangle.MultisetBlockTriangle;

/**
 * A358710 Triangle read by rows. Number T(n, k) of partitions of the multiset [1, 1, 2, 2, ..., n, n] into k nonempty submultisets, for 1 &lt;= k &lt;= 2n.
 * @author Gregory Morse
 */
public class A358710 extends MultisetBlockTriangle {

  /** Construct the sequence. */
  public A358710() {
    super(2, false);
  }
}
