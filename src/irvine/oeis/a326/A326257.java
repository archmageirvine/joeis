package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326257 MM-numbers of weakly nesting multiset partitions.
 * @author Gregory Morse
 */
public class A326257 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326257() {
    super(p -> nesting(p, true));
  }
}
