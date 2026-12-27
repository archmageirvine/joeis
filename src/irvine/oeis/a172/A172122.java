package irvine.oeis.a172;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A172122 Primes p such that 7*p^2+7*p+1 is also prime.
 * @author Gregory Morse
 */
public class A172122 extends FilterSequence {

  /** Construct the sequence. */
  public A172122() {
    super(1, new A000040(), n -> n.square().multiply(7).add(n.multiply(7)).add(1).isProbablePrime());
  }
}
