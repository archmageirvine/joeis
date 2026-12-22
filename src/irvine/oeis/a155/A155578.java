package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000404;

/**
 * A155578 Intersection of A000404 and A155717: N = a^2 + b^2 = c^2 + 7*d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155578 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155578() {
    super(1, new A000404(), new A155717());
  }
}
