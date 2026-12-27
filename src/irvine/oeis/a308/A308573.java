package irvine.oeis.a308;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A308573 Decimal expansion of convergent series Sum_{n &gt;= 1} (cos(n)/2)^n.
 * @author Gregory Morse
 */
public class A308573 extends RapidRealSum {

  /** Construct the sequence. */
  public A308573() {
    super(0, 1, false, k -> CR.valueOf(k).cos().divide(2).pow(k));
  }
}
