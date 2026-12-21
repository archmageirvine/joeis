package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a154.A154778;

/**
 * A155713 Intersection of A154778 and A155716: N = a^2 + 5b^2 = c^2 + 6d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155713 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155713() {
    super(1, new A154778(), new A155716());
  }
}
