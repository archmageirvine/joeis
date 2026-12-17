package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346295 a(n) = Sum_{k=0..n} (2^k + 1) * (2^k + 2) / 2.
 * @author Georg Fischer
 */
public class A346295 extends EgfSequence {

  /** Construct the sequence. */
  public A346295() {
    super(0, "exp(x)*(9*exp(x)+2*exp(3*x)+3*x-2)/3");
  }
}
