package irvine.oeis.a352;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A352404 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + log(1 + x).
 * @author Gregory Morse
 */
public class A352404 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A352404() {
    super(new A352691());
  }
}
