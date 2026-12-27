package irvine.oeis.a341;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a340.A340795;

/**
 * A341057 Numbers without Brazilian divisors.
 * @author Gregory Morse
 */
public class A341057 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A341057() {
    super(1, 1, new A340795(), 0);
  }
}
