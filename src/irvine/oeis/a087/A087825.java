package irvine.oeis.a087;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A087825 a(n) = number of times n occurs in A087823.
 * @author Sean A. Irvine
 */
public class A087825 extends RunLengthTransform {

  /** Construct the sequence. */
  public A087825() {
    super(1, new A087823());
  }
}
