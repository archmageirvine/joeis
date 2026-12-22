package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215990 Numerator of sum( k!/2^k, k=1..n ).
 * @author Gregory Morse
 */
public class A215990 extends LambdaSequence {

  /** Construct the sequence. */
  public A215990() {
    super(0, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Functions.FACTORIAL.z(k), Z.ONE.shiftLeft(k))).num());
  }
}
