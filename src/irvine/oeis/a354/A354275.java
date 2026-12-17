package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354275 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + arctan(x).
 * @author Gregory Morse
 */
public class A354275 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354275() {
    super(new A354117());
  }
}
