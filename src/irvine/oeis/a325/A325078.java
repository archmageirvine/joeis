package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325078 Prime numbers congruent to 4, 10 or 25 modulo 39 representable by x^2 + x*y + 127*y^2.
 * @author Gregory Morse
 */
public class A325078 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325078() {
    super(1, new CongruenceForm(39, 0, 4, 10, 25), new BinaryQuadraticForm(1, 1, 127, 2));
  }
}
