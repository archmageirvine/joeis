package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107656 Numbers k such that prime(k) = d(k)*phi(k) + 1, where d(k) is number of positive divisors of k.
 * @author Gregory Morse
 */
public class A107656 extends FilterSequence {

  /** Construct the sequence. */
  public A107656() {
    super(1, new A000027(), n -> Functions.PRIME.z(n).equals(Functions.SIGMA0.z(n).multiply(Functions.PHI.z(n)).add(1)));
  }
}
