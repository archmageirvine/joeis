package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325069 Prime numbers congruent to 9 modulo 16 representable by x^2 + 32*y^2.
 * @author Gregory Morse
 */
public class A325069 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325069() {
    super(1, new CongruenceForm(16, 0, 9), new BinaryQuadraticForm(1, 0, 32, 2));
  }
}
