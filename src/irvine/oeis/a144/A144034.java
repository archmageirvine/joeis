package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144034 Eigentriangle read by rows, T(n,k) = A123932(n-k)*A046717(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A144034 extends Eigentriangle {

  /** Construct the sequence. */
  public A144034() {
    super(1, new LambdaSequence(0, n -> Z.valueOf(n == 0 ? 1 : 4)), Input.COLUMN);
  }
}
