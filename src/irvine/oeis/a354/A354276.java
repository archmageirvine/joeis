package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354276 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + arctanh(x).
 * @author Gregory Morse
 */
public class A354276 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354276() {
    super(new A354118());
  }
}
