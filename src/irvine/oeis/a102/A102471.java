package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A102471 Numbers n such that the denominator of Sum_{k=0 to 2n} 1/k! is (2n)!.
 * @author Gregory Morse
 */
public class A102471 extends FilterSequence {

  /** Construct the sequence. */
  public A102471() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> {
      final long k = Math.multiplyExact(2, n.longValueExact());
      return Rationals.SINGLETON.sum(0, k, j -> new Q(1, Functions.FACTORIAL.z(j))).den().equals(Functions.FACTORIAL.z(k));
    });
  }
}
