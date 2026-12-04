package irvine.oeis.a400;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a105.A105521;

/**
 * A400085 Numbers that are the area + perimeter of a primitive Pythagorean triple and the area - perimeter of another primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A400085 extends IntersectionSequence {

  /** Construct the sequence. */
  public A400085() {
    super(1, new A105521(), new A400094());
  }
}
