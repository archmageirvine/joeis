package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326841
 * @author Gregory Morse
 */
public class A326841 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326841() {
    super(true, p -> sum(p) % lcm(p) == 0);
  }
}
