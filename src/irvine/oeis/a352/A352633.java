package irvine.oeis.a352;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A352633 Lexicographically earliest sequence of distinct positive integers such for any n &gt; 0, a(n) and a(n+1) are coprime and have no common 1-bits in their binary expansions.
 * @author Gregory Morse
 */
public class A352633 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A352633() {
    super(1, 1, 1, Rule.EDGE_DISJOINT_COPRIME);
  }
}
