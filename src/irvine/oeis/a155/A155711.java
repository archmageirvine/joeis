package irvine.oeis.a155;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a154.A154777;

/**
 * A155711 Intersection of A154777 and A155717: N = a^2 + 2b^2 = c^2 + 7d^2 for some positive integers a,b,c,d.
 * @author Gregory Morse
 */
public class A155711 extends IntersectionSequence {

  /** Construct the sequence. */
  public A155711() {
    super(1, new A154777(), new A155717());
  }
}
