package irvine.oeis.a336;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002808;

/**
 * A336338 Numbers k such that gcd(k, composite(k)) is even.
 * @author Gregory Morse
 */
public class A336338 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A336338() {
    super(1, 1, new A002808(), (k, v) -> (k & 1) == 0 && v.isEven());
  }
}
