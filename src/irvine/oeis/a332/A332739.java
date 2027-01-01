package irvine.oeis.a332;

import irvine.math.z.InverseUnitary;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A332739 Numbers k such that usigma(x) = k has a unique solution, where usigma(k) is the sum of unitary divisors of k (A034448).
 * @author Gregory Morse
 */
public class A332739 extends FilterSequence {

  /** Construct the sequence. */
  public A332739() {
    super(1, new A000027(), n -> InverseUnitary.sigma(n, false).size() == 1);
  }
}
