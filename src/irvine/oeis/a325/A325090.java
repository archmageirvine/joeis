package irvine.oeis.a325;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325090 Prime numbers congruent to 49 or 121 modulo 240 representable by x^2 + 960*y^2.
 * @author Gregory Morse
 */
public class A325090 extends IntersectionSequence {

  /** Construct the sequence. */
  public A325090() {
    super(1, new CongruenceForm(240, 0, 49, 121), new BinaryQuadraticForm(1, 0, 960, 2));
  }
}
