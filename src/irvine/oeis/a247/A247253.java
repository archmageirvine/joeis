package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a251.A251239;

/**
 * A247253 First differences of A251239.
 * @author Gregory Morse
 */
public class A247253 extends DifferenceSequence {

  /** Construct the sequence. */
  public A247253() {
    super(1, new A251239());
  }
}
