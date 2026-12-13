package irvine.oeis.a391;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a115.A115873;

/**
 * A391590 Numbers k for which A115873(k) = A003817(k).
 * @author Gregory Morse
 */
public class A391590 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A391590() {
    super(1, 1, new A115873(), (n, v) -> v.equals(A391588.ones(n)));
  }
}
