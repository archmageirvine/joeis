package irvine.oeis.a060;

import irvine.oeis.a246.A246655;

/**
 * A060247 Triangle whose rows are the degrees of the irreducible representations of the groups PSL(2,q) as q runs through the primes and prime powers.
 * @author Gregory Morse
 */
public class A060247 extends A060246 {

  /** Construct the sequence. */
  public A060247() {
    super(new A246655());
  }
}
