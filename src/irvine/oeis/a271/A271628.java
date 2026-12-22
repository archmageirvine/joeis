package irvine.oeis.a271;

import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a007.A007953;

/**
 * A271628 Primes that are the sum of the digits of the numbers from 1 to n, for some n.
 * @author Gregory Morse
 */
public class A271628 extends FilterSequence {

  /** Construct the sequence. */
  public A271628() {
    super(1, new PartialSumSequence(new A007953()), v -> v.isProbablePrime());
  }
}
