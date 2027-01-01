package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A192218 Numbers k such that the number of distinct prime divisors of k divides phi(k).
 * @author Gregory Morse
 */
public class A192218 extends FilterSequence {

  /** Construct the sequence. */
  public A192218() {
    super(1, new A000027().skip(1), k -> Functions.PHI.z(k).mod(Functions.OMEGA.i(k)) == 0);
  }
}
