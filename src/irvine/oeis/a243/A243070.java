package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a064.A064989;
import irvine.oeis.a241.A241909;
import irvine.oeis.triangle.LambdaTable;

/**
 * A243070 Square array read by antidiagonals: rows are successively recursivized versions of Bulgarian solitaire operation (starting from the usual "first order" version, A242424), as applied to the partitions listed in A112798.
 * @author Gregory Morse
 */
public class A243070 extends LambdaTable {

  private static final A064989 SHIFT = new A064989();
  private static final A241909 CHANGE = new A241909();

  static Z solitaire(final int order, final Z n) {
    return order == 0 || n.isOne() ? n : Functions.PRIME.z(Functions.BIG_OMEGA.i(n)).multiply(solitaire(order - 1, SHIFT.a(n)));
  }

  static Z transformed(final int order, final long n) {
    return CHANGE.a(solitaire(order, CHANGE.a(n)));
  }

  protected A243070(final boolean transform) {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> transform ? transformed(k, n - k + 1) : solitaire(k, Z.valueOf(n - k + 1)));
  }

  /** Construct the sequence. */
  public A243070() {
    this(false);
  }
}
