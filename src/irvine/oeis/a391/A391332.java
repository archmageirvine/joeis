package irvine.oeis.a391;

/**
 * A391332 Odd semiprimes k = p*q such that k = A325820(p,q), with p, q primes, where A325820 is the carryless base-3 multiplication.
 * @author Gregory Morse
 */
public class A391332 extends A391253 {

  /** Construct the sequence. */
  public A391332() {
    super(3, 3, Test.PRODUCT);
  }
}
