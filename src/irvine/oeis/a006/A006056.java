package irvine.oeis.a006;

import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006056 Number of topologies on n labeled points satisfying the T_4 axiom.
 * @author Sean A. Irvine
 */
public class A006056 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006056() {
    super(new A006058().skip(1));
  }
}
