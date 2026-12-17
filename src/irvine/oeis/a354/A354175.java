package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354175 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + tan(x).
 * @author Gregory Morse
 */
public class A354175 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354175() {
    super(new A354065());
  }
}
