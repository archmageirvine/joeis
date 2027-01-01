package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A261338 Primes p such that digitsum(p) &gt; digitsum(q) where q is the next prime after p.
 * @author Gregory Morse
 */
public class A261338 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A261338() {
    super(1, p -> Functions.DIGIT_SUM.l(p) > Functions.DIGIT_SUM.l(Functions.NEXT_PRIME.z(p)));
  }
}
