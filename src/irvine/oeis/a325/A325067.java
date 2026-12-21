package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325067 Prime numbers congruent to 1 modulo 16 representable by both x^2 + 32*y^2 and x^2 + 64*y^2.
 * @author Gregory Morse
 */
public class A325067 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325067() {
    super(1, new CongruenceForm(16, 0, 1), new IntersectionSequence(1, new BinaryQuadraticForm(1, 0, 32, 2), new BinaryQuadraticForm(1, 0, 64, 2)));
  }
}
