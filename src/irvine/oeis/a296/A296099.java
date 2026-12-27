package irvine.oeis.a296;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A296099 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, SumXOR_{k=1..n} a(k) is divisible by n, where SumXOR is the analog of summation under the binary XOR operation.
 * @author Gregory Morse
 */
public class A296099 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A296099() {
    super(1, 1, -1, Rule.PREFIX_DIVISIBLE);
  }
}
