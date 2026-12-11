package irvine.oeis.a348;

import irvine.oeis.a003.A003958;
import irvine.oeis.a276.A276086;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348998 a(n) = A348928(A276086(n)), where A348928(n) = gcd(n, A003958(n)), and A003958 is multiplicative with a(p^e) = (p-1)^e, and A276086 gives the prime product form of primorial base expansion of n.
 * @author Gregory Morse
 */
public class A348998 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348998() {
    this(new A003958());
  }

  private A348998(final A003958 shifted) {
    super(0, new A276086(), n -> n.gcd(shifted.a(n)));
  }
}
