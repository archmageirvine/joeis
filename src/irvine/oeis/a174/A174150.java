package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A174150 Triangle T(n, k) = round(c(n)/(c(k)*c(n-k))) where c(n) = ((n-1)! * n! * (n+1)!)/ 2^(n-1) if n &gt;= 2, otherwise 1, read by rows.
 * @author Gregory Morse
 */
public class A174150 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A174150() {
    super(new PartialProductSequence(0, new LambdaSequence(0, n -> n < 2 ? Z.ONE : n == 2 ? Z.SIX : Z.valueOf(n - 1).multiply(n).multiply(n + 1).divide2())), Z::multiply, ROUND);
  }
}
