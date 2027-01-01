package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A336339 Numbers composite(n) such that gcd(n,composite(n)) is even.
 * @author Gregory Morse
 */
public class A336339 extends FilterSequence {

  /** Construct the sequence. */
  public A336339() {
    super(1, new A002808(), 1, (k, v) -> (k & 1) == 0 && v.isEven());
  }
}
