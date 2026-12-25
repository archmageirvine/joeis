package irvine.oeis.a316;

import irvine.oeis.recur.DivisorTrinomialLaurent;

/**
 * A316594 a(n) equals the coefficient of x^n in Sum_{m&gt;=0} (x^m + 4 + 1/x^m)^m for n &gt;= 1.
 * @author Gregory Morse
 */
public class A316594 extends DivisorTrinomialLaurent {

  /** Construct the sequence. */
  public A316594() {
    super(4);
  }
}
