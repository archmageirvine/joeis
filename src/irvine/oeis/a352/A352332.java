package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A352332 Numbers k for which k = phi(k') + phi(k''), where phi is the Euler totient function (A000010), k' the arithmetic derivative of k (A003415) and k'' the second arithmetic derivative of k (A068346).
 * @author Gregory Morse
 */
public class A352332 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A352332() {
    super(1, 1, n -> {
      final Z d = Functions.ARD.z(n);
      return Functions.PHI.z(d).add(Functions.PHI.z(Functions.ARD.z(d))).equals(n);
    });
  }
}
