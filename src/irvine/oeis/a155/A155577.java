package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a154.A154777;
import irvine.oeis.a154.A154778;

/**
 * A155577 Intersection of A154777 and A154778: N = a^2 + 2b^2 = c^2 + 5d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155577 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155577() {
    super(1, new A154777(), new A154778());
  }
}
