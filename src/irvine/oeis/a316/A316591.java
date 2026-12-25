package irvine.oeis.a316;

import irvine.oeis.recur.DivisorTrinomialLaurent;

/**
 * A316591 a(n) equals the coefficient of x^n in Sum_{m&gt;=0} (x^m + 1 + 1/x^m)^m for n &gt;= 1.
 * @author Gregory Morse
 */
public class A316591 extends DivisorTrinomialLaurent {

  /** Construct the sequence. */
  public A316591() {
    super(1);
  }
}
