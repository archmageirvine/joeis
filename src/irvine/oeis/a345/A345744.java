package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A345744 Numbers k such that k and k+1 are products of at least 5 primes.
 * @author Gregory Morse
 */
public class A345744 extends FilterSequence {

  /** Construct the sequence. */
  public A345744() {
    super(1, new A000027(), k -> Functions.BIG_OMEGA.i(k) >= 5 && Functions.BIG_OMEGA.i(k.add(1)) >= 5);
  }
}
