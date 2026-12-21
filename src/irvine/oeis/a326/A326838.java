package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326838 Heinz numbers of non-constant integer partitions whose length and maximum both divide their sum.
 * @author Gregory Morse
 */
public class A326838 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326838() {
    super(false, p -> p[0] != p[p.length - 1] && sum(p) % p.length == 0 && sum(p) % p[0] == 0);
  }
}
