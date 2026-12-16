package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316413 Heinz numbers of integer partitions whose length divides their sum.
 * @author Gregory Morse
 */
public class A316413 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316413() {
    super(false, p -> sum(p) % p.length == 0);
  }
}
