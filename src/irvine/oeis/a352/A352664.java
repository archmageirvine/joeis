package irvine.oeis.a352;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A352664 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 - log(1 - x).
 * @author Gregory Morse
 */
public class A352664 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A352664() {
    super(new A352953());
  }
}
