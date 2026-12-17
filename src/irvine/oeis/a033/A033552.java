package irvine.oeis.a033;

import irvine.oeis.a000.A000108;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A033552 Number of partitions into Catalan numbers.
 * @author Sean A. Irvine
 */
public class A033552 extends PartSizePartitions {

  /** Construct the sequence. */
  public A033552() {
    super(0, new A000108().skip());
  }
}
