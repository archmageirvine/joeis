package irvine.oeis.a316;

import irvine.oeis.recur.DivisorTrinomialLaurent;

/**
 * A316595 a(n) equals the coefficient of x^n in Sum_{m&gt;=0} (x^m + 5 + 1/x^m)^m for n &gt;= 1.
 * @author Gregory Morse
 */
public class A316595 extends DivisorTrinomialLaurent {

  /** Construct the sequence. */
  public A316595() {
    super(5);
  }
}
