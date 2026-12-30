package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.ComponentSizeTriangle;

/**
 * A126074 Triangle read by rows: T(n,k) is the number of permutations of n elements that have the longest cycle length k.
 * @author Gregory Morse
 */
public class A126074 extends ComponentSizeTriangle {

  /** Construct the sequence. */
  public A126074() {
    super(k -> Functions.FACTORIAL.z(k - 1), true);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return super.triangleElement(n, k).subtract(super.triangleElement(n, k - 1));
  }
}
