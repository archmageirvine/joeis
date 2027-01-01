package irvine.oeis.a111;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A111182 Decimal expansion of Sum_{k&gt;=1} Pi^(-k)*prime(k).
 * @author Gregory Morse
 */
public class A111182 extends RapidRealSum {

  /** Construct the sequence. */
  public A111182() {
    super(1, 1, false,
      k -> CR.PI.pow(k).inverse().multiply(Functions.PRIME.z(k)));
  }
}
