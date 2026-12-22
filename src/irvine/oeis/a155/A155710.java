package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a092.A092572;
import irvine.oeis.a154.A154778;

/**
 * A155710 Intersection of A092572 and A154778: N = a^2 + 3b^2 = c^2 + 5d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155710 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155710() {
    super(1, new A092572(), new A154778());
  }
}
