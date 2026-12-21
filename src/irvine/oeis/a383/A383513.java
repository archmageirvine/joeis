package irvine.oeis.a383;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A383513 Heinz numbers of non conjugate Wilf partitions.
 * @author Gregory Morse
 */
public class A383513 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383513() {
    super(false, p -> !A383512.conjugateWilf(p));
  }
}
