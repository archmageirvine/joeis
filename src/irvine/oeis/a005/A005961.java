package irvine.oeis.a005;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005961 Number of acyclic disubstituted alkanes with n carbon atoms and identical substituents.
 * @author Sean A. Irvine
 */
public class A005961 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005961() {
    super(1, "(1/(1-x*A000625(x)^2)+1/(1-x*A000625(x^2)))/2");
  }
}
