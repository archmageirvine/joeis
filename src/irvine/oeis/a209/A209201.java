package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A209201 A lower bound on the number of the distinct maximum genus embedding of the complete bipartite graph K(n,n).
 * @author Gregory Morse
 */
public class A209201 extends LambdaSequence {

  /** Construct the sequence. */
  public A209201() {
    super(1, A209201::compute);
  }

  private static Z compute(final long n) {
    if ((n & 1) == 0) {
      return Z.ZERO;
    }
    final long k = n / 2;
    final Z oddProduct = Integers.SINGLETON.product(1, k, j -> Z.valueOf(2 * j - 1));
    return oddProduct.multiply(Functions.FACTORIAL.z(n - 1)).pow(n).multiply(Z.TWO.pow(k));
  }
}
