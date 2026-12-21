package irvine.oeis.a356;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356142 a(n) is the reduced numerator of the arithmetic mean of the first n terms of the sequence [n + 1/n, n &gt; 0].
 * @author Gregory Morse
 */
public class A356142 extends LambdaSequence {

  /** Construct the sequence. */
  public A356142() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(k)).add(new Q(1, k))).divide(n).num());
  }
}
