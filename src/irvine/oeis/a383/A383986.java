package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A383986 Expansion of the exponential generating function sqrt(4*exp(x) - exp(2*x) - 2) - 1.
 * @author Sean A. Irvine
 */
public class A383986 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A383986() {
    super(new EgfSequence(0, "sqrt(1+2*x-x^2)-1"), 0);
  }
}
