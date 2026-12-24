package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A403632 Numbers k such that psi(k) = phi(sigma(k)), where psi is the Dedekind psi function A001615.
 * @author Sean A. Irvine
 */
public class A403632 extends FilterSequence {

  /** Construct the sequence. */
  public A403632() {
    super(1, new A000290(), k -> Functions.DEDEKIND_PSI.z(k).equals(Functions.PHI.z(Functions.SIGMA1.z(k))));
  }
}
