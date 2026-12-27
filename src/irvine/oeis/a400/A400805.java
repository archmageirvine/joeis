package irvine.oeis.a400;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a403.A403007;
import irvine.oeis.a403.A403111;

/**
 * A400805 Numbers that are the area + hypotenuse of a primitive Pythagorean triple and the area - hypotenuse of another primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A400805 extends IntersectionSequence {

  /** Construct the sequence. */
  public A400805() {
    super(1, new A403007(), new A403111());
  }
}
