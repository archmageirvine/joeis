package irvine.oeis.a155;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155028 Primes p such that p^3 + 2*p^2 + p + 1 is also prime.
 * @author Gregory Morse
 */
public class A155028 extends FilterSequence {

  /** Construct the sequence. */
  public A155028() {
    super(1, new A000040(), n -> n.pow(3).add(n.square().multiply(2)).add(n).add(1).isProbablePrime());
  }
}
