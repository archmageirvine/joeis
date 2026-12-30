package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130981 Signature permutation of a Catalan automorphism: row 3 of A122287 and A122288.
 * @author Gregory Morse
 */
public class A130981 extends CatalanTreePermutation {

  private static SExpression spine(final int row, final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = local(row, s);
    return SExpression.cons(t.car(), spine(row, t.cdr()));
  }

  /** Construct the sequence. */
  public A130981() {
    this(3);
  }

  /**
   * Construct the postorder transform of a spine transformation.
   * @param row local rule in A089840
   */
  protected A130981(final int row) {
    super(s -> spine(row, s), Traversal.KROF);
  }
}
