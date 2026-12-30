package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.GreedyWeightMatch;

/**
 * A325984 Lexicographically earliest sequence of distinct nonnegative terms such that for any n &gt;= 0, the sum of digits of n in base 2 equals the sum of digits of a(n) in base 3.
 * @author Gregory Morse
 */
public class A325984 extends GreedyWeightMatch {

  /** Construct the sequence. */
  public A325984() {
    super(0, Long::bitCount, n -> Functions.DIGIT_SUM.i(3, n));
  }
}
