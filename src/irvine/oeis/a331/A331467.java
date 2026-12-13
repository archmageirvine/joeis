package irvine.oeis.a331;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A331467 Numbers with no common terms in their Zeckendorf and dual Zeckendorf representations.
 * @author Gregory Morse
 */
public class A331467 extends FilterSequence {

  /** Construct the sequence. */
  public A331467() {
    super(1, new A001477(), n -> Zeckendorf.encode(n).and(Zeckendorf.dual(n)).isZero());
  }
}
