package irvine.oeis.a213;

import irvine.oeis.gf.EgfSequence;

/**
 * A213323 Number of permutations of n objects such that no four-element subset is preserved.
 *
 * E.g.f.: ((x+x^2/2+2*x^3/3)*exp(-x-x^2/2-x^3/3-x^4/4)+(1+x^2/2)*exp(-x-x^2/2-x^4/4))/(1-x)
 * @author Georg Fischer
 */
public class A213323 extends EgfSequence {

  /** Construct the sequence. */
  public A213323() {
    super(0, "((((x+((x^2)/2))+((2*x^3)/3))*exp(((((-x)-((x^2)/2))-((x^3)/3))-((x^4)/4))))+((1+((x^2)/2))*exp((((-x)-((x^2)/2))-((x^4)/4)))))/(1-x)");
  }
}
