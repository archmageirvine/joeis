package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a092.A092572;
import irvine.oeis.a154.A154777;

/**
 * A155574 Intersection of A154777 and A092572: N = a^2 + 2b^2 = c^2 + 3d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155574 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155574() {
    super(1, new A154777(), new A092572());
  }
}
