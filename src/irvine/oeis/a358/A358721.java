package irvine.oeis.a358;

import irvine.oeis.triangle.MultisetBlockTriangle;

/**
 * A358721 Triangle read by rows. Number T(n, k) of partitions of the multiset [1, 1, 1, 2, 2, 2, ..., n, n, n] into k nonempty submultisets, for 1 &lt;= k &lt;= 3n.
 * @author Gregory Morse
 */
public class A358721 extends MultisetBlockTriangle {

  /** Construct the sequence. */
  public A358721() {
    super(3, false);
  }
}
