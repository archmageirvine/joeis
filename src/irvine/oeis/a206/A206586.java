package irvine.oeis.a206;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003285;

/**
 * A206586 Numbers k such that the periodic part of the continued fraction of sqrt(k) has positive even length.
 * @author Gregory Morse
 */
public class A206586 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A206586() {
    super(1, 1, new A003285(), v -> !v.isZero() && v.isEven());
  }
}
