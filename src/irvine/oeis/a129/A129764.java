package irvine.oeis.a129;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129764 Numerator of the sum of all elements of n X n X n cubic array M[i,j,k] = 1/(i+j+k-2).
 * @author Gregory Morse
 */
public class A129764 extends LambdaSequence {

  /** Construct the sequence. */
  public A129764() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> Rationals.SINGLETON.sum(1, n, j -> Rationals.SINGLETON.sum(1, n,
        i -> new Q(1, Z.valueOf(i).add(j).add(k).subtract(2))))).num());
  }
}
