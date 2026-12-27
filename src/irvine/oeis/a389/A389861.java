package irvine.oeis.a389;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.InverseTotientSums;

/**
 * A389861 Totient numbers k that divide A215240(k).
 * @author Gregory Morse
 */
public class A389861 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A389861() {
    super(1, 1, new InverseTotientSums(), (k, t) -> !t.isZero() && t.mod(k) == 0);
  }
}
