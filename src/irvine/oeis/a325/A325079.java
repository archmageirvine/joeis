package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325079 Prime numbers congruent to 1, 16, 26, 31 or 36 modulo 55 representable by both x^2 + x*y + 14*y^2 and x^2 + x*y + 69*y^2.
 * @author Gregory Morse
 */
public class A325079 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325079() {
    super(1, new CongruenceForm(55, 0, 1, 16, 26, 31, 36), new IntersectionSequence(1, new BinaryQuadraticForm(1, 1, 14, 2), new BinaryQuadraticForm(1, 1, 69, 2)));
  }
}
