package irvine.oeis.a103;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A103807 Primes p such that 2*p-27, 2*p+27, 2*p-33 and 2*p+33 are primes or -1 times primes.
 * @author Gregory Morse
 */
public class A103807 extends FilterSequence {

  /** Construct the sequence. */
  public A103807() {
    super(1, new A000040(), n ->
      n.multiply(2).subtract(27).abs().isProbablePrime() && n.multiply(2).add(27).isProbablePrime() && n
        .multiply(2).subtract(33).abs().isProbablePrime() && n.multiply(2).add(33).isProbablePrime());
  }
}
