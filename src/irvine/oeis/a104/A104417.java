package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A104417 Triangle, read by rows, equal to the matrix inverse of A104416, where A104416(n,k) = A008275(k+1,n-k+1) (Stirling numbers of the first kind).
 * @author Gregory Morse
 */
public class A104417 extends Inverse {

  /** Construct the sequence. */
  public A104417() {
    super(0, new LambdaTriangle(0, 0, 0, (n, k) -> n > 2 * k + 2 ? Z.ZERO : Functions.STIRLING1.z(k + 2, 2 * k + 2 - n)) { });
  }
}
