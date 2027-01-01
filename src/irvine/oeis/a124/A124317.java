package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A124317 Semiprimes indexed by 3-almost primes.
 * @author Gregory Morse
 */
public class A124317 extends FilterSequence {

  /** Construct the sequence. */
  public A124317() {
    super(1, new A001358(), (k, n) -> Functions.BIG_OMEGA.i(k) == 3);
  }
}
