package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A339329 Primes p such that A001414(p-1)*A001414(p+1) == q (mod p), where q is the prime before p.
 * @author Georg Fischer
 */
public class A339329 extends FilterSequence {

  /** Construct the sequence. */
  public A339329() {
    super(1, new A000040(), p -> p.isOdd() && Functions.SOPFR.z(p.subtract(1)).multiply(Functions.SOPFR.z(p.add(1))).mod(p).equals(Functions.PREV_PRIME.z(p)));
  }
}
