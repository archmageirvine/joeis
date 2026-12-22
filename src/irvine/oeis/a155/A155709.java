package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a154.A154777;

/**
 * A155709 Intersection of A154777 and A155716: N = a^2 + 2b^2 = c^2 + 6d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155709 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155709() {
    super(1, new A154777(), new A155716());
  }
}
