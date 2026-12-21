package irvine.oeis.a383;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A383532 Heinz numbers of integer partitions with distinct multiplicities (Wilf) and distinct nonzero 0-appended differences (conjugate Wilf).
 * @author Gregory Morse
 */
public class A383532 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383532() {
    super(true, p -> A383531.wilf(p) && A383512.conjugateWilf(p));
  }
}
