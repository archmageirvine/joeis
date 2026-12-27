package irvine.oeis.a340;

import irvine.oeis.GreedyXorMaskSequence;
import irvine.oeis.a000.A000040;

/**
 * A340406 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) XOR a(n+1) is a prime number as small as possible (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A340406 extends GreedyXorMaskSequence {

  /** Construct the sequence. */
  public A340406() {
    super(new A000040());
  }
}
