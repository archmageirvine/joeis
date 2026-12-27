package irvine.oeis.a308;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRealSum;

/**
 * A308511 Decimal expansion of Sum_{k&gt;=1} (k^(1/k^k) - 1).
 * @author Gregory Morse
 */
public class A308511 extends RapidRealSum {

  /** Construct the sequence. */
  public A308511() {
    super(0, 2, true, k -> CR.valueOf(k).log().divide(Z.valueOf(k).pow(k)).exp().subtract(1));
  }
}
