package irvine.oeis.a360;

import irvine.oeis.triangle.MultisetBlockTriangle;

/**
 * A360038 Triangle read by rows. Number T(n, k) of partitions of the multiset [1, 1, 1, 1, 2, 2, 2, 2, ..., n, n, n, n] into k nonempty subsets, for 4 &lt;= k &lt;= 4n.
 * @author Gregory Morse
 */
public class A360038 extends MultisetBlockTriangle {

  /** Construct the sequence. */
  public A360038() {
    super(4, true);
  }
}
