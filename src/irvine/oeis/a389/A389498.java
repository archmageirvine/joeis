package irvine.oeis.a389;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A389498 Powerful numbers whose number of powerful divisors is a square.
 * @author Gregory Morse
 */
public class A389498 extends FilterSequence {

  /** Construct the sequence. */
  public A389498() {
    super(1, new A001694(), n -> PowerfulNumberUtils.countDivisors(n).isSquare());
  }
}
