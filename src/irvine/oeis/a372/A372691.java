package irvine.oeis.a372;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a175.A175496;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372691 Numbers k such that k and k+1 are both nonsquarefree numbers whose number of divisors is a power of 2 (A175496).
 * @author Gregory Morse
 */
public class A372691 extends IntersectionSequence {

  /** Construct the sequence. */
  public A372691() {
    super(1, new A175496(), new SimpleTransformSequence(new A175496(), n -> n.subtract(1)));
  }
}
