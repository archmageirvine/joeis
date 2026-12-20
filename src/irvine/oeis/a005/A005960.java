package irvine.oeis.a005;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005960 Number of acyclic disubstituted alkanes with n carbon atoms and distinct substituents.
 * @author Sean A. Irvine
 */
public class A005960 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005960() {
    super(1, "1/(1-x*A000625(x)^2)");
  }
}
