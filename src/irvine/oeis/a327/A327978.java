package irvine.oeis.a327;

import irvine.oeis.a002.A002110;
import irvine.oeis.transform.ArithmeticDerivativePreimages;

/**
 * A327978 Numbers whose arithmetic derivative (A003415) is a primorial number (A002110) &gt; 1.
 * @author Gregory Morse
 */
public class A327978 extends ArithmeticDerivativePreimages {

  /** Construct the sequence. */
  public A327978() {
    super(() -> new A002110().skip(1));
  }
}
