package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326259 MM-numbers of crossing, capturing multiset partitions (with empty parts allowed).
 * @author Gregory Morse
 */
public class A326259 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326259() {
    super(p -> crossing(p) && capturing(p));
  }
}
