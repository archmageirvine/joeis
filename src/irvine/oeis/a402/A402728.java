package irvine.oeis.a402;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a054.A054735;

/**
 * A402728 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A402728 extends IntersectionSequence {

  /** Construct the sequence. */
  public A402728() {
    super(1, new A402689(), new A054735());
  }
}
