package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A373642 Decimal expansion of Sum_{k&gt;=1} (sin(Pi/k))^(2k).
 * @author Gregory Morse
 */
public class A373642 extends RapidRealSum {

  /** Construct the sequence. */
  public A373642() {
    super(1, 2, true, k -> CR.PI.divide(k).sin().pow(2L * k));
  }
}
