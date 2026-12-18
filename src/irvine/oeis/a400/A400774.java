package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a401.A401802;

/**
 * A401774 Number of compositions of 4*n in which the parts of even multiplicity and the parts of odd multiplicity have equal sums.
 * @author Sean A. Irvine
 */
public class A400774 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A400774() {
    super(1, new A401802(), Z.NEG_ONE::equals);
  }
}
