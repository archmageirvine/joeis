package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154449 Signature permutation of a Catalan bijection induced by generator "a" of the rightward recursing instance of Basilica group wreath recursion: a = (1,b), b = s(1,a).
 * @author Gregory Morse
 */
public class A154449 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s, final boolean swap, final boolean right) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = right
      ? SExpression.cons(s.car(), transform(s.cdr(), !swap, true))
      : SExpression.cons(transform(s.car(), !swap, false), s.cdr());
    return swap ? t.exch() : t;
  }

  /** Construct the sequence. */
  public A154449() {
    this(false, true);
  }

  /**
   * Construct the permutation.
   * @param swap start in the swapping state
   * @param right recurse on the right branch
   */
  protected A154449(final boolean swap, final boolean right) {
    super(s -> transform(s, swap, right), Traversal.LOCAL);
  }
}
