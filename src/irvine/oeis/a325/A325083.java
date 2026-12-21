package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325083 Prime numbers congruent to 1, 65 or 81 modulo 112 representable by both x^2 + 14*y^2 and x^2 + 448*y^2.
 * @author Gregory Morse
 */
public class A325083 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325083() {
    super(1, new CongruenceForm(112, 0, 1, 65, 81), new IntersectionSequence(1, new BinaryQuadraticForm(1, 0, 14, 2), new BinaryQuadraticForm(1, 0, 448, 2)));
  }
}
