package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325071 Prime numbers congruent to 1 modulo 20 representable by both x^2 + 20*y^2 and x^2 + 100*y^2.
 * @author Gregory Morse
 */
public class A325071 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325071() {
    super(1, new CongruenceForm(20, 0, 1), new IntersectionSequence(1, new BinaryQuadraticForm(1, 0, 20, 2), new BinaryQuadraticForm(1, 0, 100, 2)));
  }
}
