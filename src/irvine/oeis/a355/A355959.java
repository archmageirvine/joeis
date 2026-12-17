package irvine.oeis.a355;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A355959 Primes p such that (p+2)^(p-1) == 1 (mod p^2).
 * @author Georg Fischer
 */
public class A355959 extends FilterSequence {

  /** Construct the sequence. */
  public A355959() {
    super(1, new A000040(), p -> p.add(2).modPow(p.subtract(1), p.square()).isOne());
  }
}
