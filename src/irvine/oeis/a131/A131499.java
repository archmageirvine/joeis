package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A131499 Primes p such that nextprime(p)=p+4 and previousprime(p)&lt;p-4.
 * @author Gregory Morse
 */
public class A131499 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A131499() {
    super(1, p -> p.isOdd() && Functions.NEXT_PRIME.z(p).equals(p.add(4))
      && Functions.PREV_PRIME.z(p).compareTo(p.subtract(4)) < 0);
  }
}
