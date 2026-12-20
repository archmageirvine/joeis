package irvine.oeis.a003;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A003822 Number of commutative elements in Coxeter group E_n.
 * @author Sean A. Irvine
 */
public class A003822 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A003822() {
    super(3, "x^3*((16-52*x+45*x^2-4/(1+sqrt(1-4*x))^2)/(1-7*x+14*x^2-9*x^3)+(-6+14*x-12*x^2)/(1-4*x+5*x^2-3*x^3)+(1-x^3-x^4)/(1-x-x^2+x^5))");
  }
}
