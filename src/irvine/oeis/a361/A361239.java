package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A361239 Array read by antidiagonals: T(n,k) is the number of noncrossing k-gonal cacti with n polygons up to rotation and reflection.
 * @author Gregory Morse
 */
public class A361239 extends LambdaTable {

  static Z dihedral(final long n, final long k) {
    return A361236.rotations(n, k).add(A361236.fuss(n / 2, k, (n & 1) == 0 ? 1 : k)).divide2();
  }

  /** Construct the sequence. */
  public A361239() {
    super(0, 0, n -> new Integer[] {0, n}, (n, j) -> dihedral(j, n - j + 1));
  }
}
