package irvine.oeis.a124;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124432 Denominator of Sum_{k=1..n} 1/H(k), where H(k) = Sum_{j=1..k} 1/j is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A124432 extends LambdaSequence {

  /** Construct the sequence. */
  public A124432() {
    super(0, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.ONE).divide(Rationals.SINGLETON.sum(1, k, j -> new Q(1,
        j)))).den());
  }
}
