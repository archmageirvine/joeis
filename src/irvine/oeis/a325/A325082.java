package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325082 Prime numbers congruent to 4, 9, 14, 34 or 49 modulo 55 representable by x^2 + x*y + 69*y^2.
 * @author Gregory Morse
 */
public class A325082 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325082() {
    super(1, new CongruenceForm(55, 0, 4, 9, 14, 34, 49), new BinaryQuadraticForm(1, 1, 69, 2));
  }
}
