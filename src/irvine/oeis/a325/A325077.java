package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325077 Prime numbers congruent to 4, 10 or 25 modulo 39 representable by x^2 + x*y + 10*y^2.
 * @author Gregory Morse
 */
public class A325077 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325077() {
    super(1, new CongruenceForm(39, 0, 4, 10, 25), new BinaryQuadraticForm(1, 1, 10, 2));
  }
}
