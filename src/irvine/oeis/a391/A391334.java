package irvine.oeis.a391;

/**
 * A391334 Odd semiprimes k = p*q, with p, q primes, such that neither k = A325820(p,x) nor k = A325820(q,x) for any x, where A325820 is the carryless base-3 multiplication.
 * @author Gregory Morse
 */
public class A391334 extends A391253 {

  /** Construct the sequence. */
  public A391334() {
    super(3, 3, Test.NEITHER);
  }
}
