package irvine.oeis.a391;

/**
 * A391333 Odd semiprimes k = p*q, with p, q primes, such that either k = A325820(p,x) or k = A325820(q,x) for some x, where A325820 is the carryless base-3 multiplication.
 * @author Gregory Morse
 */
public class A391333 extends A391253 {

  /** Construct the sequence. */
  public A391333() {
    super(3, 3, Test.DIVIDES);
  }
}
