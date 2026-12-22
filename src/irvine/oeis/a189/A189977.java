package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A189977 Primes p such that d(p+1) = 2*d(p-1), where d(k) counts the divisors of k.
 * @author Gregory Morse
 */
public class A189977 extends FilterSequence {

  /** Construct the sequence. */
  public A189977() {
    super(1, new A000040(), n ->
      Functions.SIGMA.z(0, n.subtract(1)).multiply(2).equals(Functions.SIGMA.z(0, n.add(1))));
  }
}
