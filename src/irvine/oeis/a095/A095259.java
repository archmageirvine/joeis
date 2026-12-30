package irvine.oeis.a095;

import irvine.oeis.InverseSequence;

/**
 * A095259 Smallest m such that A095258(m) = n.
 * @author Gregory Morse
 */
public class A095259 extends InverseSequence {

  /** Construct the sequence. */
  public A095259() {
    super(1, new A095258());
  }
}
