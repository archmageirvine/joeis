package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325076 Prime numbers congruent to 1, 16 or 22 modulo 39 neither representable by x^2 + x*y + 10*y^2 nor by x^2 + x*y + 127*y^2.
 * @author Gregory Morse
 */
public class A325076 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325076() {
    super(1, new CongruenceForm(39, 0, 1, 16, 22), new UnionSequence(1, new BinaryQuadraticForm(1, 1, 10, 2), new BinaryQuadraticForm(1, 1, 127, 2)));
  }
}
