package irvine.oeis.a330;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A330601 Array T read by antidiagonals: T(m,n) is the number of lattice walks from (0,0) to (m,n) using one step from {(3,0), (2,1), (1,2), (0,3)} and all other steps from {(1,0), (0,1)}.
 * @author Gregory Morse
 */
public class A330601 extends LambdaArray {

  /** Construct the sequence. */
  public A330601() {
    super(0, (n, k) -> {
      final long m = (long) n + k - 2;
      return m <= 0 ? Z.ZERO : Binomial.binomial(m, n).add(Binomial.binomial(m, k)).multiply(m);
    });
  }
}
