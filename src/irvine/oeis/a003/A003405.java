package irvine.oeis.a003;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A003405 G.f.: (1 + x^4 + x^7 + 2*x^8 + x^9 + x^12 + x^16)/Product_{i=1..8} (1 - x^i).
 * @author Sean A. Irvine
 */
public class A003405 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A003405() {
    super(0, "(1+x^4+x^7+2*x^8+x^9+x^12+x^16)/((1-x)*(1-x^2)*(1-x^3)*(1-x^4)*(1-x^5)*(1-x^6)*(1-x^7)*(1-x^8))");
  }
}
