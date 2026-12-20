package irvine.oeis.a245;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245206 Odd primes p with E_{p-3}(1/4) == 0 (mod p), where E_n(x) denotes the Euler polynomial of degree n.
 * @author Georg Fischer
 */
public class A245206 extends FilterSequence {

  /** Construct the sequence. */
  public A245206() {
    super(1, new A000040(), p -> p.isOdd() && A245204.residue(p.longValueExact()) == 0);
  }
}
