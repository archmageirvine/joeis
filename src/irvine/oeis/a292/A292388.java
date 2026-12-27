package irvine.oeis.a292;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A292388 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, SumXOR_{k=1..n} a(k) is prime (where SumXOR is the analog of summation under the binary XOR operation).
 * @author Gregory Morse
 */
public class A292388 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A292388() {
    super(1, 1, -1, Rule.PREFIX_PRIME);
  }
}
