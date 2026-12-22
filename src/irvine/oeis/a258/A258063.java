package irvine.oeis.a258;

import irvine.oeis.InverseSequence;

/**
 * A258063 Smallest m such that A258062(m) = n.
 * @author Gregory Morse
 */
public class A258063 extends InverseSequence {

  /** Construct the sequence. */
  public A258063() {
    super(1, 1, new A258062(), 1);
  }
}
