package irvine.oeis.a255;

import irvine.oeis.InverseSequence;
import irvine.oeis.a251.A251604;

/**
 * A255972 Smallest number m such that A251604(m) = n.
 * @author Gregory Morse
 */
public class A255972 extends InverseSequence {

  /** Construct the sequence. */
  public A255972() {
    super(1, 1, new A251604(), 1);
  }
}
