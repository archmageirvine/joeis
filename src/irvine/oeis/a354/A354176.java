package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354176 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + tanh(x).
 * @author Gregory Morse
 */
public class A354176 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354176() {
    super(new A354066());
  }
}
