package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A130746 Triangle read by rows: T(n,m) = binomial(n+m,1+n), 1&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A130746 extends LambdaTable {

  /** Construct the sequence. */
  public A130746() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.ONE.add(n)));
  }
}
