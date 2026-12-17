package irvine.oeis.a213;

import irvine.oeis.gf.EgfSequence;

/**
 * A213324 Number of permutations of n objects such that no five-element subset is preserved.
 * @author Georg Fischer
 */
public class A213324 extends EgfSequence {

  /** Construct the sequence. */
  public A213324() {
    super(0, "((x^2/2+2*x^3/3+7*x^4/24)*exp(-x-x^2/2-x^3/3-x^4/4-x^5/5)+x*exp(-x-x^2/2-x^4/4-x^5/5)+exp(-x-x^2/2-x^5/5)+exp(-x-x^3/3-x^5/5)-exp(-x-x^2/2-x^3/3-x^5/5))/(1-x)");
  }
}
