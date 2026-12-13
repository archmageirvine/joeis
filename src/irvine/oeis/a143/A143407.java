package irvine.oeis.a143;

import irvine.oeis.FilterSequence;
import irvine.oeis.a270.A270562;

/**
 * A143407 Largest number k such that the reduced totient function psi(k) = A002174(n).
 * @author Gregory Morse
 */
public class A143407 extends FilterSequence {

  /** Construct the sequence. */
  public A143407() {
    super(new A270562(), NONZERO);
  }
}
