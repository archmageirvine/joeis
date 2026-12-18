package irvine.oeis.a094;

import irvine.oeis.FilterSequence;
import irvine.oeis.a076.A076980;

/**
 * A094133 Leyland primes: 3, together with primes of form x^y + y^x, for x &gt; y &gt; 1.
 * @author Georg Fischer
 */
public class A094133 extends FilterSequence {

  /** Construct the sequence. */
  public A094133() {
    super(1, new A076980(), PRIME);
  }
}
