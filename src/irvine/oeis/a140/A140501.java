package irvine.oeis.a140;

import irvine.oeis.base.DigitSetRows;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A140501 Ten-digit numbers with all distinct digits such that the string formed by the last k digits is divisible by k for any k &lt;= 10.
 * @author Gregory Morse
 */
public class A140501 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A140501() {
    super("0123456789", n -> n >= 1000000000L && DigitSetRows.suffixDivisible(n));
  }
}
