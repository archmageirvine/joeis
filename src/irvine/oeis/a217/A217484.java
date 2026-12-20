package irvine.oeis.a217;

import irvine.oeis.gf.EgfSequence;

/**
 * A217484 Partial sums of the numbers in sequence A080253.
 * @author Georg Fischer
 */
public class A217484 extends EgfSequence {

  /** Construct the sequence. */
  public A217484() {
    super(0, "exp(x)*(1/(2-exp(2*x))+x/2-log(2-exp(2*x))/4)");
  }
}
