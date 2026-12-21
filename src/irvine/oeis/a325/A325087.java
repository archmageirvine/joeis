package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325087 Prime numbers congruent to 1 or 169 modulo 240 representable by both x^2 + 150*y^2 and x^2 + 960*y^2.
 * @author Gregory Morse
 */
public class A325087 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325087() {
    super(1, new CongruenceForm(240, 0, 1, 169), new IntersectionSequence(1, new BinaryQuadraticForm(1, 0, 150, 2), new BinaryQuadraticForm(1, 0, 960, 2)));
  }
}
