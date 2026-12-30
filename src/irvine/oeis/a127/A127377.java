package irvine.oeis.a127;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A127377 Signature-permutation of a Catalan automorphism, auxiliary bijection for Callan's 2006 bijection on Dyck Paths.
 * @author Gregory Morse
 */
public class A127377 extends CatalanTreePermutation {

  static SExpression map(final SExpression s, final boolean variant) {
    final SExpression result = new SExpression();
    for (final SExpression t : s) {
      result.add(transform(t, variant));
    }
    return result;
  }

  static SExpression transform(final SExpression s, final boolean variant) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.car().isPair()) {
      return SExpression.cons(transform(s.cdr(), variant), s.car());
    }
    if (!s.cdr().isPair()) {
      return SExpression.cons(s.cdr(), variant ? transform(s.car(), true) : map(s.car(), false));
    }
    return map(s, variant);
  }

  /** Construct the sequence. */
  public A127377() {
    super(s -> transform(s, false), Traversal.LOCAL);
  }
}
