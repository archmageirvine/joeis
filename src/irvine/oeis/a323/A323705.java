package irvine.oeis.a323;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A323705 Odd primes p such that ((p+1)/2)^(p-1) == 1 (mod p^2).
 * @author Georg Fischer
 */
public class A323705 extends FilterSequence {

  /** Construct the sequence. */
  public A323705() {
    super(1, new A000040(), p -> p.isOdd() && p.add(1).divide2().modPow(p.subtract(1), p.square()).isOne());
  }
}
