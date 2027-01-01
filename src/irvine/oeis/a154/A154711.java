package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A154711 Squares such that square-+5 are primes.
 * @author Gregory Morse
 */
public class A154711 extends FilterSequence {

  /** Construct the sequence. */
  public A154711() {
    super(1, new A000290(), n -> n.subtract(5).isProbablePrime() && n.add(5).isProbablePrime());
  }
}
