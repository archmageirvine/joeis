package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327473
 * @author Gregory Morse
 */
public class A327473 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327473() {
    super(false, p -> sum(p) % p.length == 0 && contains(p, sum(p) / p.length));
  }
}
