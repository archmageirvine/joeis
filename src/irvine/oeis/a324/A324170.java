package irvine.oeis.a324;

import irvine.oeis.MultisetPartitionPattern;

/**
 * A324170 Numbers whose multiset multisystem (A302242) is crossing.
 * @author Gregory Morse
 */
public class A324170 extends MultisetPartitionPattern {

  /** Construct the sequence. */
  public A324170() {
    super(p -> crossing(p));
  }
}
