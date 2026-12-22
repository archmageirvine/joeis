package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A115103 Primes p such that p-1 and p+1 have the same number of prime factors with multiplicity.
 * @author Gregory Morse
 */
public class A115103 extends FilterSequence {

  /** Construct the sequence. */
  public A115103() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.subtract(1)).equals(Functions.BIG_OMEGA.z(n.add(1))));
  }
}
