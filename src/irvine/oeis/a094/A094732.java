package irvine.oeis.a094;

import irvine.oeis.gf.EgfSequence;

/**
 * A094732 Number of connected ordered 5-element multiantichains on a labeled n-set.
 * @author Georg Fischer
 */
public class A094732 extends EgfSequence {

  /** Construct the sequence. */
  public A094732() {
    super(0, "exp(31*x)-20*exp(23*x)+60*exp(19*x)+20*exp(17*x)+5*exp(16*x)-95*exp(15*x)-120*exp(14*x)+150*exp(13*x)+180*exp(12*x)-420*exp(11*x)-110*exp(10*x)+620*exp(9*x)+160*exp(8*x)-690*exp(7*x)+840*exp(6*x)-936*exp(5*x)-1140*exp(4*x)+3560*exp(3*x)-3010*exp(2*x)+1095*exp(x)-150");
  }
}
