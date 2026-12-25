package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A248971 Triangular array read by rows.  T(n,k)=C(k,2)+C(n-k,2),n&gt;=2,1&lt;=k&lt;=floor(n/2).
 * @author Gregory Morse
 */
public class A248971 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A248971() {
    super(2, 2, 1, 1, n -> Math.floorDiv(n, 2), (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k), Z.TWO).add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.TWO)));
  }
}
