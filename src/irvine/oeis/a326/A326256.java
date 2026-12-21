package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326256 MM-numbers of nesting multiset partitions.
 * @author Gregory Morse
 */
public class A326256 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326256() {
    super(p -> nesting(p, false));
  }
}
