package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000045;

/**
 * A160684 Numbers k &gt;= 1 such that A000045(k)/A000005(k) is an integer.
 * @author Gregory Morse
 */
public class A160684 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A160684() {
    super(1, 1, new A000045().skip(), (k, n) -> n.mod(Functions.SIGMA0.l(k)) == 0);
  }
}
