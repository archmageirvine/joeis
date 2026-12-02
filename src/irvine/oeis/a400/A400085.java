package irvine.oeis.a400;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a105.A105521;

/**
 * A400085 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A400085 extends IntersectionSequence {

  /** Construct the sequence. */
  public A400085() {
    super(1, new A105521(), new A400094());
  }
}
