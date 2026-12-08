package irvine.oeis.a364;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a292.A292943;
import irvine.oeis.a292.A292944;

/**
 * A364295 Numbers k such that A292943(k) = A292944(k).
 * @author Gregory Morse
 */
public class A364295 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A364295() {
    this(new A292944());
  }

  private A364295(final A292944 mirror) {
    super(1, 1, new A292943(), (k, v) -> v.equals(mirror.a(k)));
  }
}
