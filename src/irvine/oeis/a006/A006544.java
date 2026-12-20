package irvine.oeis.a006;

import irvine.oeis.a003.A003426;
import irvine.oeis.transform.EulerTransform;

/**
 * A006544 Number of stable forests with n nodes.
 * @author Sean A. Irvine
 */
public class A006544 extends EulerTransform {

  /** Construct the sequence. */
  public A006544() {
    super(0, new A003426(), 1L);
  }
}
