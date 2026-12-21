package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325074 Prime numbers congruent to 9 modulo 20 representable by x^2 + 100*y^2.
 * @author Gregory Morse
 */
public class A325074 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325074() {
    super(1, new CongruenceForm(20, 0, 9), new BinaryQuadraticForm(1, 0, 100, 2));
  }
}
