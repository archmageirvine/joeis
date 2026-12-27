package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144778 Square array T(n,k) read by antidiagonals upwards. Mobius function interleaved with k-1 zeros in each column. Every second value in the first row is either 1 or -1. Redheffer type matrix.
 * @author Gregory Morse
 */
public class A144778 extends LambdaArray {

  /** Construct the sequence. */
  public A144778() {
    super(1, 1, 1, 1, (n, k) -> n == 1 ? ((k & 1) == 0 ? Z.NEG_ONE : Z.ONE) : n % k == 0 ? Functions.MOBIUS.z(n / k) : Z.ZERO);
  }
}
