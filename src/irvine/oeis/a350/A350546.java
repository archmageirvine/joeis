package irvine.oeis.a350;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003285;

/**
 * A350546 Numbers k such that the period of the continued fraction for sqrt(k) is a prime.
 * @author Gregory Morse
 */
public class A350546 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A350546() {
    super(1, 1, new A003285(), v -> v.isProbablePrime());
  }
}
