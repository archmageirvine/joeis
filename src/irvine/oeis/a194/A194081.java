package irvine.oeis.a194;

import irvine.oeis.InverseSequence;
import irvine.oeis.a005.A005375;

/**
 * A194081 Smallest m such that A005375(m) = n.
 * @author Gregory Morse
 */
public class A194081 extends InverseSequence {

  /** Construct the sequence. */
  public A194081() {
    super(0, 0, new A005375(), 0);
  }
}
