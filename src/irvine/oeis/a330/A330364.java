package irvine.oeis.a330;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A330364 Values of abs(P(x)), with P(x) = (1/72)*x^6 + (1/24)*x^5 - (1583/72)*x^4 - (3161/24)*x^3 + (200807/36)*x^2 + (97973/3)*x - 11351, for -45 &lt;= x &lt;= 12, sorted by size. All values in the given range are prime.
 * @author Georg Fischer, Gregory Morse
 */
public class A330364 extends FiniteSequence {

  /** Construct the sequence. */
  public A330364() {
    super(1, FINITE, new Z[0]);
    final Z[] terms = new A330363().getInitTerms();
    Arrays.setAll(terms, k -> terms[k].abs());
    Arrays.sort(terms);
    for (final Z t : terms) {
      add(t);
    }
  }
}
