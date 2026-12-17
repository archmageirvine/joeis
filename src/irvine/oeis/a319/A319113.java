package irvine.oeis.a319;

import irvine.oeis.gf.PrimePartEgf;

/**
 * A319113 Expansion of e.g.f. Product_{k&gt;=1} (1 + x^prime(k)/prime(k)).
 * @author Gregory Morse
 */
public class A319113 extends PrimePartEgf {

  /** Construct the sequence. */
  public A319113() {
    super(true, true);
  }
}
