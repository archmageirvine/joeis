package irvine.oeis.a023;

import irvine.oeis.a000.A000961;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A023893 Number of partitions of n into prime power parts (1 included); number of nonisomorphic Abelian subgroups of symmetric group S_n.
 * @author Sean A. Irvine
 */
public class A023893 extends PartSizePartitions {

  /** Construct the sequence. */
  public A023893() {
    super(0, new A000961());
  }
}
