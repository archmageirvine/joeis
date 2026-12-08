package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.LudicSieve;
import irvine.oeis.a000.A000027;

/**
 * A276569 Numbers such that ludic factor of n (A272565) does not divide n.
 * @author Gregory Morse
 */
public class A276569 extends FilterSequence {

  /** Construct the sequence. */
  public A276569() {
    this(new LudicSieve());
  }

  private A276569(final LudicSieve sieve) {
    super(1, new A000027(), n -> !n.mod(sieve.first(n)).isZero());
  }
}
