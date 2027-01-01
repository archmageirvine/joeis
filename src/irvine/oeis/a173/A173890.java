package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A173890 Triangle T(n, k) = c(n)/(c(k)*c(n-k)) where c(n) = (n-2)!*(n-1)!*n!*(n+1)!*(n+3)!/1440 with c(0) = c(1) = 1 and c(2) = 2, read by rows.
 * @author Gregory Morse
 */
public class A173890 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A173890() {
    super(new PrependSequence(0, new PartialProductSequence(3, new LambdaSequence(3, n -> Z.valueOf(n - 2).multiply(n - 1).multiply(n).multiply(n + 1).multiply(n + 3))), 1, 1, 2), Z::multiply, Z::divide);
  }
}
