package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;

/**
 * A256792 Numbers whose minimal alternating squares representation has positive trace.
 * @author Gregory Morse
 */
public class A256792 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256792() {
    super(1, 0, new A256791(), t -> t.signum() > 0);
  }
}
