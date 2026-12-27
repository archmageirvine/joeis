package irvine.oeis.a278;

import irvine.oeis.InverseSequence;
import irvine.oeis.a260.A260731;

/**
 * A278517 a(n) = smallest k for which A260731(k) = n.
 * @author Gregory Morse
 */
public class A278517 extends InverseSequence {

  /** Construct the sequence. */
  public A278517() {
    super(0, 0, new A260731(), 0);
  }
}
