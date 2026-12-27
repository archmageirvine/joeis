package irvine.oeis.a355;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A355166 Lexicographically earliest sequence of distinct positive integers such for any n &gt; 0, n and a(n) are coprime and have no common 1-bits in their binary expansions.
 * @author Gregory Morse
 */
public class A355166 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A355166() {
    super(1, 1, -1, Rule.INDEX_DISJOINT_COPRIME);
  }
}
