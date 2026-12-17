package irvine.oeis.a354;

import irvine.oeis.transform.DistinctFactorialExponents;

/**
 * A354172 Product_{n&gt;=1} (1 + x^n)^(a(n)/n!) = 1 + sinh(x).
 * @author Gregory Morse
 */
public class A354172 extends DistinctFactorialExponents {

  /** Construct the sequence. */
  public A354172() {
    super(new A354056());
  }
}
