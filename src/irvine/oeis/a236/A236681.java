package irvine.oeis.a236;

import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.EgyptianFractionSolutions;
import irvine.oeis.FiniteSequence;

/**
 * A236681 Positive integers a such that there exist integers b, c &gt; 0 with 1/a + 1/b + 1/c = 1/2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A236681 extends FiniteSequence {

  private static Collection<Z> terms(final int length, final int denominator, final int column) {
    final Collection<Z> res = column < 0 ? new TreeSet<>() : new ArrayList<>();
    for (final long[] terms : EgyptianFractionSolutions.solutions(length, denominator, false)) {
      if (column < 0) {
        for (final long t : terms) {
          res.add(Z.valueOf(t));
        }
      } else {
        res.add(Z.valueOf(terms[column]));
      }
    }
    return res;
  }

  /**
   * Construct a projection of the solutions.
   * @param length number of terms
   * @param denominator denominator of the target unit fraction
   * @param column zero-based column, or -1 for all distinct values
   */
  protected A236681(final int length, final int denominator, final int column) {
    super(1, FINITE, terms(length, denominator, column));
  }

  /** Construct the sequence. */
  public A236681() {
    this(3, 2, -1);
  }
}
