package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A204420 Triangle T(n,k) giving number of degree-2n permutations which decompose into exactly k cycles of even length, k=0..n.
 * @author Gregory Morse
 */
public class A204420 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A204420() {
    super(0, 2, n -> n / 2, n -> 1,
      n -> (n & 1) == 0 ? Functions.FACTORIAL.z(n - 1) : Z.ZERO, n -> (n & 1) == 0 ? Functions.FACTORIAL.z(n - 1) : Z.ZERO);
  }
}
