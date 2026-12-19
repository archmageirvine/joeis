package irvine.oeis.a087;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A087824 a(n) = number of times n occurs in A087817.
 * @author Sean A. Irvine
 */
public class A087824 extends RunLengthTransform {

  /** Construct the sequence. */
  public A087824() {
    super(1, new A087817());
  }
}
