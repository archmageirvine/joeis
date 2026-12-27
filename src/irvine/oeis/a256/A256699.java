package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;

/**
 * A256699 Numbers with negative triangular trace.
 * @author Gregory Morse
 */
public class A256699 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256699() {
    super(1, 0, new A256697(), t -> t.signum() < 0);
  }
}
