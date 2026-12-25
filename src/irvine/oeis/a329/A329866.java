package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryWordResistance;

/**
 * A329866 Numbers whose binary expansion has its runs-resistance equal to its cuts-resistance minus 1.
 * @author Gregory Morse
 */
public class A329866 extends FilterSequence {

  private A329866(final BinaryWordResistance resistance) {
    super(1, new A000027(), n -> resistance.difference(n).equals(Z.NEG_ONE));
  }

  /** Construct the sequence. */
  public A329866() {
    this(new BinaryWordResistance());
  }
}
