package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A318942 Triangle read by rows: T(n,k) = number of Dyck paths with n nodes and altitude k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A318942 extends Triangle {

  /** Construct the sequence. */
  public A318942() {
    setOffset(1);
  }

  @Override
  public Z compute(final int row, final int col) {
    final int n = row + 1;
    final int k = col + 1;
    return Z.valueOf(k).equals(Z.ONE) ? Functions.FIBONACCI.z(Z.TWO.multiply(n)
      .subtract(1)) : (Z.valueOf(n).equals(Z.valueOf(k)) ? Z.ONE : (Z.valueOf(n).equals(Z.valueOf(k)
      .add(1)) ? get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact() - 1),
      Math.toIntExact(k - 1)).multiply(2).add(get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact() - 1), Math.toIntExact(Z.valueOf(k)
      .subtract(1).longValueExact() - 1))) : ((Z.valueOf(n).compareTo(Z.valueOf(k)
      .add(2)) >= 0) ? get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact() - 1),
      Math.toIntExact(k - 1)).multiply(2).add(get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact() - 1), Math.toIntExact(Z.valueOf(k)
      .subtract(1).longValueExact() - 1))).subtract(get(Math.toIntExact(Z.valueOf(n)
      .subtract(2).longValueExact() - 1), Math.toIntExact(Z.valueOf(k)
      .subtract(1).longValueExact() - 1))).add(Functions.FIBONACCI.z(Z.TWO.multiply(n).subtract(Z.TWO
      .multiply(k)).subtract(2))) : Z.ZERO)));
  }
}
