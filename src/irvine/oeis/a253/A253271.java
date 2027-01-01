package irvine.oeis.a253;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A253271 Decimal expansion of Sum_{k&gt;=0} r^(-2^k), where r = golden ratio.
 * @author Gregory Morse
 */
public class A253271 extends RapidRealSum {

  /** Construct the sequence. */
  public A253271() {
    super(1, 0, true,
      k -> CR.PHI.pow(1L << k).inverse());
  }
}
