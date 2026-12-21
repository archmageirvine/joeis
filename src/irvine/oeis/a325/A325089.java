package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325089 Prime numbers congruent to 49 or 121 modulo 240 representable by x^2 + 150*y^2.
 * @author Gregory Morse
 */
public class A325089 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325089() {
    super(1, new CongruenceForm(240, 0, 49, 121), new BinaryQuadraticForm(1, 0, 150, 2));
  }
}
