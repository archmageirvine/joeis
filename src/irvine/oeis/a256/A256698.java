package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;

/**
 * A256698 Numbers with positive triangular trace.
 * @author Gregory Morse
 */
public class A256698 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256698() {
    super(1, 0, new A256697(), t -> t.signum() > 0);
  }
}
