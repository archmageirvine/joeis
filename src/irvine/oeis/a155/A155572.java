package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;
import irvine.oeis.a154.A154777;
import irvine.oeis.a154.A154778;

/**
 * A155572 Intersection of A000404, A154777 and A154778: N = a^2 + b^2 = c^2 + 2d^2 = e^2 + 5f^2 for some positive integers a,b,c,d,e,f.
 * @author Gregory Morse
 */
public class A155572 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155572() {
    super(1, new IntersectionSequence(new A000404(), new A154777()), new A154778());
  }
}
