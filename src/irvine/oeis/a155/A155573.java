package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;
import irvine.oeis.a092.A092572;
import irvine.oeis.a154.A154777;

/**
 * A155573 Intersection of A000404, A154777 and A092572: N = a^2 + b^2 = c^2 + 2d^2 = e^2 + 3f^2 for some positive integers a,b,c,d,e,f.
 * @author Gregory Morse
 */
public class A155573 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155573() {
    super(1, new IntersectionSequence(new A000404(), new A154777()), new A092572());
  }
}
