package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A383988 Series expansion of the exponential generating function -postLie(1-exp(x)) where postLie(x) = -log((1 + sqrt(1-4*x)) / 2) (given by A006963).
 * @author Sean A. Irvine
 */
public class A383988 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A383988() {
    super(new EgfSequence(0, "log((1+sqrt(1+4*x))/2)"), 0);
  }
}
