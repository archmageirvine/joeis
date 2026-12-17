package irvine.oeis.a005;

import irvine.oeis.gf.EgfSequence;

/**
 * A005465 Number of n-dimensional hypotheses allowing for conditional independence.
 * @author Sean A. Irvine
 */
public class A005465 extends EgfSequence {

  /** Construct the sequence. */
  public A005465() {
    super(0, "exp(exp(x)+2*x-1)-exp(3*x)");
  }
}
