package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A109423 Numbers n such that sigma(n)/bigomega(n) is an integer [sigma(n) = sum of divisors of n; bigomega(n) = number of prime divisors of n, counted with multiplicity].
 * @author Gregory Morse
 */
public class A109423 extends FilterSequence {

  /** Construct the sequence. */
  public A109423() {
    super(1, new A000027(), n -> !n.equals(Z.ONE) && Functions.SIGMA1.z(n).mod(Functions.BIG_OMEGA.l(n)) == 0);
  }
}
