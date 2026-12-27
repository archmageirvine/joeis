package irvine.oeis.a340;

import irvine.oeis.GreedyXorMaskSequence;
import irvine.oeis.a000.A000045;

/**
 * A340447 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) XOR a(n+1) is a Fibonacci number as small as possible (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A340447 extends GreedyXorMaskSequence {

  /** Construct the sequence. */
  public A340447() {
    super(new A000045().skip());
  }
}
