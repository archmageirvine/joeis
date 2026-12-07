package irvine.oeis.a246;

import irvine.oeis.a243.A243071;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A246682 Permutation of natural numbers: a(1) = 0, a(2) = 1, and for n &gt; 1, a(2n) = nthcomposite(a(n)), a(2n-1) = nthprime(a(A064989(2n-1))), where nthprime = A000040, nthcomposite = A002808, and A064989(n) shifts the prime factorization of n one step towards smaller primes.
 * = nthprime(a(A064989(2n-1))), where nthprime = A000040, nthcomposite = A002808, and A064989(n) shifts the prime
 * factorization of n one step towards smaller primes.
 * @author Gregory Morse
 */
public class A246682 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A246682() {
    super(1, new A246378(), new A243071());
  }
}
