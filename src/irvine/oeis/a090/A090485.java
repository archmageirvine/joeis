package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A090485 a(n) = Floor[(Exp[n/PrimePi[n]]-1)/Log[n]].
 * @author Gregory Morse
 */
public class A090485 extends LambdaSequence {

  /** Construct the sequence. */
  public A090485() {
    super(2, n -> CR.valueOf(n).divide(Functions.PRIME_PI.z(n)).exp().subtract(1).divide(CR.valueOf(n).log()).floor());
  }
}
