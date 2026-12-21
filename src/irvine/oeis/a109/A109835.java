package irvine.oeis.a109;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A109835 Primes connected to two primes by the (p+1)/2 and 2p-1 operators.
 * @author Gregory Morse
 */
public class A109835 extends FilterSequence {

  /** Construct the sequence. */
  public A109835() {
    super(1, new A000040(), p -> p.isOdd() && p.add(1).divide2().isProbablePrime() && p.multiply2().subtract(1).isProbablePrime());
  }
}
