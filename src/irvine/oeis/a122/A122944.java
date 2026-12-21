package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A122944 Triangle read by rows: Row n is the expansion of the characteristic polynomial of an n X n submatrix of A131218 (0 &lt;= i,j &lt; n).
 * @author Gregory Morse
 */
public class A122944 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A122944() {
    super(1, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((((i - 1) ^ ((i - 1) / 2)) & ((j - 1) ^ ((j - 1) / 2))) == 0 ? 1 : 0);
  }
}
