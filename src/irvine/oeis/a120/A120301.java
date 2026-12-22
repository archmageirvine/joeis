package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120301 Absolute value of numerator of the sum of all elements of the n X n matrix M with M[i,j] = (-1)^(i+j)*i/j for i,j = 1..n.
 * @author Gregory Morse
 */
public class A120301 extends LambdaSequence {

  /** Construct the sequence. */
  public A120301() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, j -> Rationals.SINGLETON.sum(1, n, i -> new Q(Z.valueOf(-1)
        .pow(Z.valueOf(i).add(j)).multiply(i), j))).num().abs());
  }
}
