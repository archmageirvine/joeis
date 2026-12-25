package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A209435 Table T(m,n), read by antidiagonals, is the number of subsets of {1,...,n} which do not contain two elements whose difference is m+1.
 * @author Gregory Morse
 */
public class A209435 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A209435() {
    super(0, 0, 0, -1, (n, m) -> Integers.SINGLETON.product(0, m, i -> Functions.FIBONACCI.z(new Q(Z.valueOf(n).add(i), Z.valueOf(m).add(1)).add(2).floor())));
  }
}
