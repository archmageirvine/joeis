package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352331 Numbers k for which phi(k) = phi(k''), where phi is the Euler totient function (A000010) and k'' the second arithmetic derivative of k (A068346).
 * @author Gregory Morse
 */
public class A352331 extends FilterSequence {

  /** Construct the sequence. */
  public A352331() {
    super(1, new A000027(), n -> Functions.PHI.z(n).equals(Functions.PHI.z(Functions.ARD.z(Functions.ARD.z(n)))));
  }
}
