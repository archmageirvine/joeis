package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327476
 * @author Gregory Morse
 */
public class A327476 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327476() {
    super(true, p -> sum(p) % p.length != 0 || !contains(p, sum(p) / p.length));
  }
}
