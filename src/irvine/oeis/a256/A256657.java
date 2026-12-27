package irvine.oeis.a256;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a255.A255973;

/**
 * A256657 Numbers for which the minimal alternating Fibonacci representation has negative trace.
 * @author Gregory Morse
 */
public class A256657 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256657() {
    super(1, 0, new A255973(), t -> t.signum() < 0);
  }
}
