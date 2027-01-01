package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A109422 Numbers n such that tau(n)/bigomega(n) is not an integer [tau(n) =number of divisors of n; bigomega(n)=number of prime divisors of n, counted with multiplicities].
 * @author Gregory Morse
 */
public class A109422 extends FilterSequence {

  /** Construct the sequence. */
  public A109422() {
    super(1, new A000027(), n -> !n.equals(Z.ONE) && Functions.SIGMA0.z(n).mod(Functions.BIG_OMEGA.l(n)) != 0);
  }
}
