package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A363952 Number of integer partitions of n with low mode k.
 * @author Gregory Morse
 */
public class A363952 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A363952() {
    super(0, false, (n, p) -> extremeMode(p, false));
  }
}
