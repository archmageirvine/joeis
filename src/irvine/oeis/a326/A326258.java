package irvine.oeis.a326;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A326258 MM-numbers of unsortable multiset partitions (with empty parts allowed).
 * @author Gregory Morse
 */
public class A326258 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A326258() {
    super(p -> unsortable(p));
  }
}
