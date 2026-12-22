package irvine.oeis.a236;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A236044 Primes p such that p^4 + p + 1 is prime.
 * @author Gregory Morse
 */
public class A236044 extends FilterSequence {

  /** Construct the sequence. */
  public A236044() {
    super(1, new A000040(), n -> n.pow(4).add(n).add(1).isProbablePrime());
  }
}
