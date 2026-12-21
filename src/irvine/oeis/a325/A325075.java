package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325075 Prime numbers congruent to 1, 16 or 22 modulo 39 representable by both x^2 + x*y + 10*y^2 and x^2 + x*y + 127*y^2.
 * @author Gregory Morse
 */
public class A325075 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325075() {
    super(1, new CongruenceForm(39, 0, 1, 16, 22), new IntersectionSequence(1, new BinaryQuadraticForm(1, 1, 10, 2), new BinaryQuadraticForm(1, 1, 127, 2)));
  }
}
