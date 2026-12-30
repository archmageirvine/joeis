package irvine.oeis.a321;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A321609 Array read by antidiagonals: T(n,k) is the number of inequivalent binary n X n matrices with k ones, under row and column permutations.
 * @author Gregory Morse
 */
public class A321609 extends LambdaTriangle {

  private static Z count(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    if (k > (long) n * n) {
      return Z.ZERO;
    }
    // With k ones there are at most k nonempty rows or columns.
    final CycleIndex s = SymmetricGroup.create(Math.min(n, k)).cycleIndex();
    return s.op(HararyMultiply.OP, s).applyOnePlusXToTheN(k).coeff(k).toZ();
  }

  /** Construct the sequence. */
  public A321609() {
    super(0, (n, k) -> count(k, n - k));
  }
}
