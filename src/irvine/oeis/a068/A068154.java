package irvine.oeis.a068;

import irvine.oeis.gf.GfSequence;

/**
 * A068154 Numerators of coefficients in power series for (Product_{i=1..5} (x+i)) / (Product_{i=1..5} (i-x)) = Sum_{n&gt;=0} a(n)/b(n)*x^n.
 * @author Sean A. Irvine
 */
public class A068154 extends GfSequence {

  /** Construct the sequence. */
  public A068154() {
    super(0, "((1+x)*(2+x)*(3+x)*(4+x)*(5+x))/((1-x)*(2-x)*(3-x)*(4-x)*(5-x))");
  }
}
