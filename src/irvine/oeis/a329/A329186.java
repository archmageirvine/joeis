package irvine.oeis.a329;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A329186 Decimal expansion of Sum_{n&gt;=1} n^(1/n)/n!.
 * @author Gregory Morse
 */
public class A329186 extends RapidRealSum {

  /** Construct the sequence. */
  public A329186() {
    super(1, 1, true, k -> CR.valueOf(k).pow(CR.valueOf(k).inverse()).divide(Functions.FACTORIAL.z(k)));
  }
}
