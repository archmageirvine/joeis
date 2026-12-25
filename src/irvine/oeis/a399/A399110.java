package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A399110 Number of endofunctions on [2n] with exactly n isolated fixed points.
 * @author Gregory Morse
 */
public class A399110 extends LambdaSequence {

  /** Construct the sequence. */
  public A399110() {
    super(0, n -> Rationals.SINGLETON.sum(0, n, j -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(j)).multiply(Z.valueOf(j).pow(j)).multiply(Functions.FACTORIAL.z(Z.valueOf(2).multiply(n))), Functions.FACTORIAL.z(Z.valueOf(n).subtract(j)).multiply(Functions.FACTORIAL.z(j)).multiply(Functions.FACTORIAL.z(n)))).toZ());
  }
}
