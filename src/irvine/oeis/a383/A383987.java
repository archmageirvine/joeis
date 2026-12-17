package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A383987 Series expansion of the exponential generating function -tridend(-(1-exp(x))) where tridend(x) = (1 - 3*x - sqrt(1+6*x+x^2)) / (4*x) (A001003).
 * @author Sean A. Irvine
 */
public class A383987 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A383987() {
    super(new EgfSequence(0, "(1+3*x-sqrt(1+6*x+x^2))/(4*x)"), 0);
  }
}
