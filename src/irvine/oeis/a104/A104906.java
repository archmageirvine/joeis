package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A104906 Numbers k such that d(k)*reversal(k)=phi(k), where d(k) is number of positive divisors of k.
 * @author Gregory Morse
 */
public class A104906 extends FilterSequence {

  /** Construct the sequence. */
  public A104906() {
    super(1, new A000027(), n -> Functions.SIGMA0.z(n).multiply(Functions.REVERSE.z(n)).equals(Functions.PHI.z(n)));
  }
}
