package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryWordResistance;

/**
 * A329862 Positive integers whose binary expansion has cuts-resistance 2.
 * @author Gregory Morse
 */
public class A329862 extends FilterSequence {

  /** Construct the sequence. */
  public A329862() {
    super(1, new A000027(), n -> BinaryWordResistance.cuts(n).equals(Z.TWO));
  }
}
