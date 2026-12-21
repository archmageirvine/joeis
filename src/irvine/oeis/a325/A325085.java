package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325085 Prime numbers congruent to 9, 25 or 57 modulo 112 representable by x^2 + 14*y^2.
 * @author Gregory Morse
 */
public class A325085 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325085() {
    super(1, new CongruenceForm(112, 0, 9, 25, 57), new BinaryQuadraticForm(1, 0, 14, 2));
  }
}
