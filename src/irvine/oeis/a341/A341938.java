package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A341938 Numbers m such that the geometric mean of tau(m) and phi(m) is an integer where phi is the Euler totient function (A000010) and tau is the number of divisors function (A000005).
 * @author Gregory Morse
 */
public class A341938 extends FilterSequence {

  /** Construct the sequence. */
  public A341938() {
    super(1, new A000027(), k -> Functions.TAU.z(k).multiply(Functions.PHI.z(k)).isSquare());
  }
}
