package irvine.oeis.a360;

import irvine.oeis.triangle.MultisetBlockTriangle;

/**
 * A360039 Triangle read by rows. Number T(n, k) of partitions of the multiset [1, 1, 1, 1, 1, 2, 2, 2, 2, 2, ..., n, n, n, n, n] into k nonempty subsets, for 5 &lt;= k &lt;= 5n.
 * @author Gregory Morse
 */
public class A360039 extends MultisetBlockTriangle {

  /** Construct the sequence. */
  public A360039() {
    super(5, true);
  }
}
