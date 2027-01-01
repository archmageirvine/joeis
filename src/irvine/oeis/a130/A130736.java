package irvine.oeis.a130;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A130736 Primes p such that p+2, p*(p+2) + 12 and p*(p+2) + 14 are also prime.
 * @author Gregory Morse
 */
public class A130736 extends FilterSequence {

  /** Construct the sequence. */
  public A130736() {
    super(1, new A000040(), k -> k.add(2).isProbablePrime() && k.multiply(k.add(2)).add(12).isProbablePrime() && k.multiply(k.add(2)).add(14).isProbablePrime());
  }
}
