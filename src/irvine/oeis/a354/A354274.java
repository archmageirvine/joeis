package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354274 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + arcsinh(x).
 * @author Gregory Morse
 */
public class A354274 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354274() {
    super(new A354116());
  }
}
