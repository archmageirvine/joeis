package irvine.oeis.a277;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a158.A158919;

/**
 * A277724 Intersection of A158919 and A277722.
 * @author Gregory Morse
 */
public class A277724 extends IntersectionSequence {

  /** Construct the sequence. */
  public A277724() {
    super(1, new A158919(), new A277722());
  }
}
