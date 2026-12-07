package irvine.oeis.a267;

import irvine.oeis.MultiplicativeSequence;

/**
 * A267099 Fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes: a(1) = 1; a(prime(k)) = A267101(k), a(x*y) = a(x)*a(y) for x, y &gt; 1.
 * @author Gregory Morse
 */
public class A267099 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A267099() {
    this(new A267101());
  }

  private A267099(final A267101 pairing) {
    super(1, (p, e) -> pairing.partner(p).pow(e));
  }
}
