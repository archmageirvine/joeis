package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A118921 Triangle read by rows: T(n,k) is the number of Grand Dyck paths of semilength n having first return to the x-axis at (2k,0) (n,k &gt;= 1). (A Grand Dyck path of semilength n is a path in the half-plane x &gt;= 0, starting at (0,0), ending at (2n,0) and consisting of steps u=(1,1) and d=(1,-1)).
 * @author Gregory Morse
 */
public class A118921 extends LambdaTriangle {

  /** Construct the sequence. */
  public A118921() {
    super(1, 1, 1, (n, k) -> Functions.CATALAN.z(k - 1).multiply(Binomial.binomial(2L * (n - k), n - k)).multiply2());
  }
}
