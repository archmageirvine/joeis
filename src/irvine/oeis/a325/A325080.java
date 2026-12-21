package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325080 Prime numbers congruent to 1, 16, 26, 31 or 36 modulo 55 neither representable by x^2 + x*y + 14*y^2 nor by x^2 + x*y + 69*y^2.
 * @author Gregory Morse
 */
public class A325080 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325080() {
    super(1, new CongruenceForm(55, 0, 1, 16, 26, 31, 36), new UnionSequence(1, new BinaryQuadraticForm(1, 1, 14, 2), new BinaryQuadraticForm(1, 1, 69, 2)));
  }
}
