package irvine.oeis.a308;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A308258 Decimal expansion of convergent series Sum_{n &gt;= 1} (sin(n)/2)^n.
 * @author Gregory Morse
 */
public class A308258 extends RapidRealSum {

  /** Construct the sequence. */
  public A308258() {
    super(0, 1, false, k -> CR.valueOf(k).sin().divide(2).pow(k));
  }
}
