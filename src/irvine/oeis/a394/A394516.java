package irvine.oeis.a394;

import irvine.oeis.gf.EgfSequence;

/**
 * A394516 Number of rooted binary time-consistent leaf-labeled galled trees with n leaves.
 * @author Sean A. Irvine
 */
public class A394516 extends EgfSequence {

  /** Construct the sequence. */
  public A394516() {
    super(0, "reversion(x-x^2/2-x^3/(2*(1-x)^2))");
  }
}
