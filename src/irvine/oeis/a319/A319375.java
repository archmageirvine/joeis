package irvine.oeis.a319;

import irvine.oeis.triangle.PartitionBlockSizeTriangle;

/**
 * A319375 Number T(n,k) of entries in the k-th blocks of all set partitions of [n] when blocks are ordered by decreasing lengths (and increasing smallest elements); triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A319375 extends PartitionBlockSizeTriangle {

  /** Construct the sequence. */
  public A319375() {
    super(false);
  }
}
