package irvine.oeis.a402;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a401.A401416;

/**
 * A402690 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A402690 extends IntersectionSequence {

  /** Construct the sequence. */
  public A402690() {
    super(1, new A402689(), new A401416());
  }
}
