package irvine.oeis.a360;

import irvine.oeis.triangle.MultisetBlockTriangle;

/**
 * A360037 Triangle read by rows. Number T(n, k) of partitions of the multiset [1, 1, 1, 2, 2, 2, ..., n, n, n] into k nonempty subsets, for 3 &lt;= k &lt;= 3n.
 * @author Gregory Morse
 */
public class A360037 extends MultisetBlockTriangle {

  /** Construct the sequence. */
  public A360037() {
    super(3, true);
  }
}
