package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A383989 Series expansion of the exponential generating function ff6^!(exp(x)-1) where ff6^!(x) = x * (1-3*x-x^2+x^3) / (1+3*x+x^2-x^3).
 * @author Sean A. Irvine
 */
public class A383989 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A383989() {
    super(new EgfSequence(0, "x*(1-3*x-x^2+x^3)/(1+3*x+x^2-x^3)"), 0);
  }
}
