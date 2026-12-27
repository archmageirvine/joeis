package irvine.oeis.a147;

import irvine.oeis.base.DigitSetRows;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A147749 Eight-digit numbers with all distinct digits with property that the string formed by the last k digits is divisible by k for any 1&lt;=k&lt;=8.
 * @author Gregory Morse
 */
public class A147749 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A147749() {
    super("0123456789", n -> n >= 10000000 && n < 100000000 && DigitSetRows.suffixDivisible(n));
  }
}
