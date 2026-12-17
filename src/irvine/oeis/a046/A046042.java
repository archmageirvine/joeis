package irvine.oeis.a046;

import irvine.oeis.a000.A000583;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A046042 Number of partitions of n into fourth powers.
 * @author Sean A. Irvine
 */
public class A046042 extends PartSizePartitions {

  /** Construct the sequence. */
  public A046042() {
    super(1, new A000583().skip());
  }
}
