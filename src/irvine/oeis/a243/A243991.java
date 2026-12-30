package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A243991 Decimal expansion of sum of reciprocals of Bell numbers for n&gt;0.
 * @author Gregory Morse
 */
public class A243991 extends RapidRationalSum {

  /** Construct the sequence. */
  public A243991() {
    super(1, 1, 2, k -> new Q(Z.ONE, Functions.BELL.z(k)));
  }
}
