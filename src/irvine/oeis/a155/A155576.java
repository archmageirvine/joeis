package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;

/**
 * A155576 Intersection of A000404 and A155716: N = a^2 + b^2 = c^2 + 6d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155576 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155576() {
    super(1, new A000404(), new A155716());
  }
}
