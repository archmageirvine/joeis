package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A336358 Sigma(k) has at least the same number of distinct prime factors as k.
 * @author Gregory Morse
 */
public class A336358 extends FilterSequence {

  /** Construct the sequence. */
  public A336358() {
    super(1, new A000027(), n -> Functions.OMEGA.i(Functions.SIGMA.z(n)) >= Functions.OMEGA.i(n));
  }
}
