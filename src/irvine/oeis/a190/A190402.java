package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A190402 Number n for which phi(n) = phi(n'), where phi is the Euler totient function and n' the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A190402 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A190402() {
    super(1, 2, n -> Functions.PHI.z(n).equals(Functions.PHI.z(Functions.ARD.z(n))));
  }
}
