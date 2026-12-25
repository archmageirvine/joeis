package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryWordResistance;

/**
 * A330029 Numbers whose binary expansion has cuts-resistance &lt;= 2.
 * @author Gregory Morse
 */
public class A330029 extends FilterSequence {

  /** Construct the sequence. */
  public A330029() {
    super(1, new A001477(), n -> BinaryWordResistance.cuts(n).compareTo(Z.TWO) <= 0);
  }
}
