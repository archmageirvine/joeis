package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052513 Number of labeled trees of height at most 3.
 * @author Sean A. Irvine
 */
public class A052513 extends EgfSequence {

  /** Construct the sequence. */
  public A052513() {
    super(0, "x*exp((x*exp((x*exp(x)))))");
  }
}
