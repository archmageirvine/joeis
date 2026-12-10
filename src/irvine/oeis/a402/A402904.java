package irvine.oeis.a402;

import irvine.oeis.a006.A006094;
import irvine.oeis.transform.GilbreathTransformSequence;

/**
 * A402904 Gilbreath transform of A006094.
 * @author Sean A. Irvine
 */
public class A402904 extends GilbreathTransformSequence {

  /** Construct the sequence. */
  public A402904() {
    super(1, new A006094());
    next();
  }
}
