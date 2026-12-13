package irvine.oeis.a391;

/**
 * A391335 Odd semiprimes k = p*q, with p, q primes &gt; 3, such that either k = A325820(p,x) or k = A325820(q,x) for some x, where A325820 is the carryless base-3 multiplication.
 * @author Gregory Morse
 */
public class A391335 extends A391253 {

  /** Construct the sequence. */
  public A391335() {
    super(5, 3, Test.DIVIDES);
  }
}
