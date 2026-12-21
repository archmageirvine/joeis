package irvine.oeis.a325;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.prime.BinaryQuadraticForm;
import irvine.oeis.prime.CongruenceForm;

/**
 * A325088 Prime numbers congruent to 1 or 169 modulo 240 representable neither by x^2 + 150*y^2 nor by x^2 + 960*y^2.
 * @author Gregory Morse
 */
public class A325088 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A325088() {
    super(1, new CongruenceForm(240, 0, 1, 169), new UnionSequence(1, new BinaryQuadraticForm(1, 0, 150, 2), new BinaryQuadraticForm(1, 0, 960, 2)));
  }
}
