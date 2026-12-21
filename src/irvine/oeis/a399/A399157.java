package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.transform.HankelPermanentSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A399157 Array read by ascending antidiagonals: A(n,k) is the permanent of the n X n Hankel matrix whose generic entry is M(i,j,k) = (i + j - 1)^k, with k &gt;= 0.
 * @author Gregory Morse
 */
public class A399157 extends LambdaTriangle {

  /** Construct the sequence. */
  public A399157() {
    super(0, (n, k) -> HankelPermanentSequence.permanent(n - k, j -> Z.valueOf(j + 1).pow(k)));
  }
}
