package irvine.oeis.a325;

import java.util.function.BiPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.EulerSquareFormSequence;

/**
 * A325380 Numbers k in A228058 such that also A001065(k) is in A228058.
 * @author Gregory Morse
 */
public class A325380 extends EulerSquareFormSequence {

  private static boolean eulerCandidate(final Z n) {
    if (!n.isOdd()) {
      return false;
    }
    final Z p = Functions.CORE.z(n);
    if (p.mod(4) != 1 || !p.isProbablePrime()) {
      return false;
    }
    final int e = Functions.VALUATION.i(n, p);
    return (e & 3) == 1 && n.compareTo(p.pow(e)) > 0;
  }

  /** Construct the sequence. */
  public A325380() {
    super(0, false);
  }

  @Override
  protected BiPredicate<Z, Z> select(final Z square) {
    return (p, power) -> eulerCandidate(Functions.ALIQUOT.z(square.multiply(power)));
  }
}
