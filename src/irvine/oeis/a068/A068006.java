package irvine.oeis.a068;

import irvine.oeis.a000.A000009;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A068006 Number of partitions of n into distinct partition numbers.
 * @author Sean A. Irvine
 */
public class A068006 extends PartSizePartitions {

  /** Construct the sequence. */
  public A068006() {
    super(0, new A000009().skip());
  }
}
