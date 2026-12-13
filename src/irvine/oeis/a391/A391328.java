package irvine.oeis.a391;

/**
 * A391328 Odd semiprimes k = p*q, p, q primes &gt; 3, such that either k = A048720(p,x) or k = A048720(q,x) for some x, where A048720 is the carryless binary multiplication.
 * @author Gregory Morse
 */
public class A391328 extends A391253 {

  /** Construct the sequence. */
  public A391328() {
    super(5, 2, Test.DIVIDES);
  }
}
