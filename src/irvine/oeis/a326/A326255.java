package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326255 MM-numbers of capturing multiset partitions.
 * @author Gregory Morse
 */
public class A326255 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326255() {
    super(p -> capturing(p));
  }
}
