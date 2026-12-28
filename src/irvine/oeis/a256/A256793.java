package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;

/**
 * A256793 Numbers whose minimal alternating squares representation has positive trace.
 * @author Gregory Morse
 */
public class A256793 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256793() {
    super(1, 0, new A256791(), t -> t.signum() < 0);
  }
}
