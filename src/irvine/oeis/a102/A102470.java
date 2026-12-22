package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A102470 Numbers n such that denominator of Sum_{k=0 to n} 1/k! is n!.
 * @author Gregory Morse
 */
public class A102470 extends FilterSequence {

  /** Construct the sequence. */
  public A102470() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Rationals.SINGLETON.sum(0, n.longValueExact(), k -> new Q(1,
        Functions.FACTORIAL.z(k))).den().equals(Functions.FACTORIAL.z(n)));
  }
}
