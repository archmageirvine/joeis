package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.recur.GreedyDisjointBits;

/**
 * A262155 Lexicographically earliest sequence of distinct positive integers such that for any n&gt;0, n and a(n) have no common 1-bit in their binary representations, and no two successive terms have a common 1-bit in their binary representations.
 * @author Gregory Morse
 */
public class A262155 extends GreedyDisjointBits {

  /** Construct the sequence. */
  public A262155() {
    super(1, 1);
  }

  @Override
  protected Z forbidden(final int n) {
    return n == 1 ? Z.ONE : term(n - 1).or(Z.valueOf(n));
  }
}
