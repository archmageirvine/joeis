package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052514 Number of labeled trees of height at most 4.
 * @author Sean A. Irvine
 */
public class A052514 extends EgfSequence {

  /** Construct the sequence. */
  public A052514() {
    super(0, "x*exp((x*exp((x*exp((x*exp(x)))))))");
  }
}
