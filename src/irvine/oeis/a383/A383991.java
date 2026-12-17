package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383991 Series expansion of the exponential generating function exp(-tridend(-x)) - 1 where tridend(x) = (1 - 3*x - sqrt(1-6*x+x^2)) / (4*x) (A001003).
 * @author Sean A. Irvine
 */
public class A383991 extends EgfSequence {

  /** Construct the sequence. */
  public A383991() {
    super(0, "exp((1+3*x-sqrt(1+6*x+x^2))/(4*x))-1");
  }
}
