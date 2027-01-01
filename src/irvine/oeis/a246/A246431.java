package irvine.oeis.a246;

import irvine.oeis.InverseSequence;
import irvine.oeis.a101.A101403;

/**
 * A246431 Smallest m such that A101403(m) = n.
 * @author Gregory Morse
 */
public class A246431 extends InverseSequence {

  /** Construct the sequence. */
  public A246431() {
    super(1, new A101403());
  }
}
