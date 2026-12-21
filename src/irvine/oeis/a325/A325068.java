package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325068 Prime numbers congruent to 1 modulo 16 representable neither by x^2 + 32*y^2 nor by x^2 + 64*y^2.
 * @author Gregory Morse
 */
public class A325068 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325068() {
    super(1, new CongruenceForm(16, 0, 1), new UnionSequence(1, new BinaryQuadraticForm(1, 0, 32, 2), new BinaryQuadraticForm(1, 0, 64, 2)));
  }
}
