package irvine.oeis.a379;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A379317 Positive integers with a unique even prime index.
 * @author Gregory Morse
 */
public class A379317 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A379317() {
    super(false, p -> odd(p) == p.length - 1);
  }
}
