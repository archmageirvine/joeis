package irvine.oeis.a316;

import irvine.oeis.recur.DivisorTrinomialLaurent;

/**
 * A316592 a(n) equals the coefficient of x^n in Sum_{m&gt;=0} (x^m + 2 + 1/x^m)^m for n &gt;= 1.
 * @author Gregory Morse
 */
public class A316592 extends DivisorTrinomialLaurent {

  /** Construct the sequence. */
  public A316592() {
    super(2);
  }
}
