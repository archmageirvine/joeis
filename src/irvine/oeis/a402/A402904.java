package irvine.oeis.a402;

import irvine.oeis.a006.A006094;
import irvine.oeis.transform.GilbreathTransformSequence;

/**
 * A402904 allocated for Vaso Pavli\u010di\u0107.
 * @author Sean A. Irvine
 */
public class A402904 extends GilbreathTransformSequence {

  /** Construct the sequence. */
  public A402904() {
    super(1, new A006094());
    next();
  }
}
