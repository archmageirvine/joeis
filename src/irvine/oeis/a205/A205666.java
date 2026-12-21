package irvine.oeis.a205;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.a065.A065306;
import irvine.oeis.a065.A065307;

/**
 * A205666 Fixed points of permutations A065306 and A065307.
 * @author Gregory Morse
 */
public class A205666 extends IntersectionSequence {

  /** Construct the sequence. */
  public A205666() {
    super(1, new FixedPointPositionSequence(1, new A065306(), 1), new FixedPointPositionSequence(1,
            new A065307(), 1));
  }
}
