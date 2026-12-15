package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326837
 * @author Gregory Morse
 */
public class A326837 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326837() {
    super(false, p -> sum(p) % p[0] == 0 && sum(p) % p.length == 0);
  }
}
