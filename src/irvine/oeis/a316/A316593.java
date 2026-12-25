package irvine.oeis.a316;

import irvine.oeis.recur.DivisorTrinomialLaurent;

/**
 * A316593 a(n) equals the coefficient of x^n in Sum_{m&gt;=0} (x^m + 3 + 1/x^m)^m for n &gt;= 1.
 * @author Gregory Morse
 */
public class A316593 extends DivisorTrinomialLaurent {

  /** Construct the sequence. */
  public A316593() {
    super(3);
  }
}
