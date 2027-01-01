package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A343819 Numbers k such that k and k+1 have the same number of Fermi-Dirac factors (A064547).
 * @author Gregory Morse
 */
public class A343819 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A343819() {
    super(1, 1, n -> Functions.INFINITARY_SIGMA0.z(n).equals(Functions.INFINITARY_SIGMA0.z(n + 1)));
  }
}
