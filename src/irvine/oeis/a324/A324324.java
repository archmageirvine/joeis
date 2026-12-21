package irvine.oeis.a324;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A324324 MM-numbers of crossing set partitions.
 * @author Gregory Morse
 */
public class A324324 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A324324() {
    super(p -> isSetPartition(p) && crossing(p));
  }
}
