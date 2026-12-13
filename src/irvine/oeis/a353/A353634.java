package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A353634 Nondeficient numbers k such that phi(k) = phi(sigma(k)) and A003958(k) = A003958(sigma(k)).
 * @author Gregory Morse
 */
public class A353634 extends FilterSequence {

  /** Construct the sequence. */
  public A353634() {
    super(1, new A353635(), n -> Functions.SIGMA1.z(n).compareTo(n.multiply2()) >= 0);
  }
}
