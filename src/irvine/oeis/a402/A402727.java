package irvine.oeis.a402;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a054.A054735;
import irvine.oeis.a401.A401416;

/**
 * A402727 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A402727 extends IntersectionSequence {

  /** Construct the sequence. */
  public A402727() {
    super(1, new A401416(), new A054735());
  }
}
