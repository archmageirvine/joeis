package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A346207 Numbers k such that k and k+1 are products of at least 6 primes.
 * @author Gregory Morse
 */
public class A346207 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A346207() {
    super(1, new A000027(), n -> Functions.BIG_OMEGA.i(n) >= 6);
  }
}
