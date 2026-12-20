package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006678 Number of planted binary phylogenetic trees with n labels.
 * @author Sean A. Irvine
 */
public class A006678 extends EgfSequence {

  /** Construct the sequence. */
  public A006678() {
    super(0, "(1-sqrt(1-2*x-2*x^2))/(1+x)");
  }
}
