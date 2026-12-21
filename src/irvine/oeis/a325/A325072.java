package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325072 Prime numbers congruent to 1 modulo 20 neither representable by x^2 + 20*y^2 nor by x^2 + 100*y^2.
 * @author Gregory Morse
 */
public class A325072 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325072() {
    super(1, new CongruenceForm(20, 0, 1), new UnionSequence(1, new BinaryQuadraticForm(1, 0, 20, 2), new BinaryQuadraticForm(1, 0, 100, 2)));
  }
}
