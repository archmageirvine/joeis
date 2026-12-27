package irvine.oeis.a308;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A308059 Lexicographically earliest sequence of positive terms such that for any distinct m and n, a(m) XOR (2*a(m+1)) &lt;&gt; a(n) XOR (2*a(n+1)) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A308059 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A308059() {
    super(1, 1, 1, Rule.EDGE_SHIFT_XOR);
  }
}
