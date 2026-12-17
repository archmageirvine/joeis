package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346375 a(n) = Sum_{k=0..n} (2^k + 2) * (2^k + 3) / 2.
 * @author Georg Fischer
 */
public class A346375 extends EgfSequence {

  /** Construct the sequence. */
  public A346375() {
    super(0, "exp(x)*(1+15*exp(x)+2*exp(3*x)+9*x)/3");
  }
}
