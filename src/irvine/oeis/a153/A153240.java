package irvine.oeis.a153;

import irvine.lisp.SExpression;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A153240 Balance of general trees as ordered by A014486, variant A.
 * @author Gregory Morse
 */
public class A153240 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A153240() {
    super(new A014486(), k -> balance(k, true));
  }

  private static long balance(final SExpression tree, final boolean includeCenter) {
    final int half = tree.size() / 2;
    long diff = 0;
    for (int k = 0; k < half; ++k) {
      diff += (tree.get(tree.size() - 1 - k).countParens() - tree.get(k).countParens()) / 2;
    }
    return (tree.size() & 1) == 1 && (includeCenter || diff == 0)
      ? diff + balance(tree.get(half), includeCenter) : diff;
  }

  /**
   * Compute the difference between right and left subtree weights.
   * @param tree the Dyck encoding
   * @param includeCenter whether to include the middle child even if the sides differ
   * @return the balance
   */
  public static Z balance(final Z tree, final boolean includeCenter) {
    return Z.valueOf(balance(SExpression.binexp2pars(tree), includeCenter));
  }
}
