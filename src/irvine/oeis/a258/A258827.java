package irvine.oeis.a258;

import irvine.oeis.InverseSequence;

/**
 * A258827 Smallest m such that A258767(m) = n.
 * @author Gregory Morse
 */
public class A258827 extends InverseSequence {

  /** Construct the sequence. */
  public A258827() {
    super(1, new A258767());
  }
}
