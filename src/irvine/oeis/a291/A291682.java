package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A291682 Numbers k such that phi(psi(phi(k))) = psi(phi(psi(k))).
 * @author Gregory Morse
 */
public class A291682 extends FilterSequence {

  /** Construct the sequence. */
  public A291682() {
    super(1, new A000027(), n -> Functions.PHI.z(Functions.DEDEKIND_PSI.z(Functions.PHI.z(n))).equals(Functions.DEDEKIND_PSI.z(Functions.PHI.z(Functions.DEDEKIND_PSI.z(n)))));
  }
}
