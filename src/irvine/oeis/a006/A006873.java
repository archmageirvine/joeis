package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006873 Number of alternating 4-signed permutations.
 * @author Sean A. Irvine
 */
public class A006873 extends EgfSequence {

  /** Construct the sequence. */
  public A006873() {
    super(0, "(sin(x)+cos(3*x))/cos(4*x)");
  }
}
