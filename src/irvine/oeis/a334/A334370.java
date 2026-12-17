package irvine.oeis.a334;

import irvine.oeis.gf.PrimePartEgf;

/**
 * A334370 Expansion of e.g.f. Product_{k&gt;=1} (1 + x^prime(k) / prime(k)!).
 * @author Gregory Morse
 */
public class A334370 extends PrimePartEgf {

  /** Construct the sequence. */
  public A334370() {
    super(true, false);
  }
}
