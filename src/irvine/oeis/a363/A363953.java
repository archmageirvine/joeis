package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A363953 Number of integer partitions of n with high mode k.
 * @author Gregory Morse
 */
public class A363953 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A363953() {
    super(0, false, (n, p) -> extremeMode(p, true));
  }
}
