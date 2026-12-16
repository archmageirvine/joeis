package irvine.oeis.a357;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A357848 Heinz numbers of integer partitions whose length is twice their alternating sum.
 * @author Gregory Morse
 */
public class A357848 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A357848() {
    super(true, p -> p.length == 2 * alternating(p));
  }
}
