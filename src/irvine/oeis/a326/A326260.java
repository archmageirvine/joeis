package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326260 MM-numbers of capturing, non-nesting multiset partitions (with empty parts allowed).
 * @author Gregory Morse
 */
public class A326260 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326260() {
    super(p -> capturing(p) && !nesting(p, false));
  }
}
