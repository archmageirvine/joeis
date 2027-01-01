package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A090486 a(n) = Floor[(Pi/2)*(Exp[3+Prime[n]/n])/Log[n]].
 * @author Gregory Morse
 */
public class A090486 extends LambdaSequence {

  /** Construct the sequence. */
  public A090486() {
    super(2, n -> CR.HALF_PI.multiply(CR.valueOf(Functions.PRIME.z(n)).divide(n).add(3).exp()).divide(CR.valueOf(n).log()).floor());
  }
}
