package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;
import irvine.oeis.a154.A154778;

/**
 * A155575 Intersection of A000404 and A154778: N = a^2 + b^2 = c^2 + 5d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155575 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155575() {
    super(1, new A000404(), new A154778());
  }
}
