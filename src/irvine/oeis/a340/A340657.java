package irvine.oeis.a340;

import irvine.oeis.FilterPositionSequence;

/**
 * A340657 Numbers with a twice-balanced factorization.
 * @author Gregory Morse
 */
public class A340657 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A340657() {
    super(1, 1, new A340655(), t -> t.signum() > 0);
  }
}
