package irvine.oeis.a006;

import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006057 Number of topologies on n labeled points satisfying axioms T_0-T_4.
 * @author Sean A. Irvine
 */
public class A006057 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006057() {
    super(new A006059().skip(1));
  }
}
