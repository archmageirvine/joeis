package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A255190 a(1)=3; a(n) = read the next a(n-1) decimal digits of Pi.
 * @author Georg Fischer
 */
public class A255190 extends FiniteSequence {

  protected A255190(final int base) {
    super(1, BRIEF, new Z[0]);
    final DecimalExpansionSequence pi = new DecimalExpansionSequence(1, CR.PI, base);
    Z length = Z.ONE;
    for (int k = 0; k < 3; ++k) {
      Z term = Z.ZERO;
      for (int j = length.intValueExact(); j > 0; --j) {
        term = term.multiply(base).add(pi.next());
      }
      add(term);
      length = term;
    }
  }

  /** Construct the sequence. */
  public A255190() {
    this(10);
  }
}
