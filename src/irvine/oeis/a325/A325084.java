package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325084 Prime numbers congruent to 1, 65 or 81 modulo 112 neither representable by x^2 + 14*y^2 nor by x^2 + 448*y^2.
 * @author Gregory Morse
 */
public class A325084 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325084() {
    super(1, new CongruenceForm(112, 0, 1, 65, 81), new UnionSequence(1, new BinaryQuadraticForm(1, 0, 14, 2), new BinaryQuadraticForm(1, 0, 448, 2)));
  }
}
