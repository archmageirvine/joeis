package irvine.oeis.a319;

import irvine.oeis.gf.PrimePartEgf;

/**
 * A319112 Expansion of e.g.f. Product_{k&gt;=1} 1/(1 - x^prime(k)/prime(k)).
 * @author Gregory Morse
 */
public class A319112 extends PrimePartEgf {

  /** Construct the sequence. */
  public A319112() {
    super(false, true);
  }
}
