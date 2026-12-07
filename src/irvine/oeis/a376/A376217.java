package irvine.oeis.a376;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A376217 Powerful numbers whose sum of powerful divisors (including 1) is even.
 * @author Gregory Morse
 */
public class A376217 extends FilterSequence {

  /** Construct the sequence. */
  public A376217() {
    super(1, new A001694(), n -> PowerfulNumberUtils.sumDivisors(n).isEven());
  }
}
