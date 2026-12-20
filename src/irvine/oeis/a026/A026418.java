package irvine.oeis.a026;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A026418 Number of ordered trees with n edges and having no branches of length 1.
 * @author Sean A. Irvine
 */
public class A026418 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A026418() {
    super(0, "2/(1+sqrt(1-4*x^2/(1-x+x^2)))");
  }
}
