package irvine.oeis.a233;

import irvine.oeis.a020.A020330;
import irvine.oeis.a267.A267508;

/**
 * A233312 Terms of A114994 which are c-equivalent to "c-squares" (A020330).
 * @author Gregory Morse
 */
public class A233312 extends A267508 {

  /** Construct the sequence. */
  public A233312() {
    super(0, new A020330().prepend(0));
  }
}
