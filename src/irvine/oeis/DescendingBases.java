package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Representations of a positive integer in decreasing bases, ending in unary.
 * Each digit must fit in one decimal place.
 * @author Gregory Morse
 */
public class DescendingBases extends FiniteSequence {

  private static List<Z> expansions(final int number, final int firstBase) {
    final List<Z> terms = new ArrayList<>();
    for (int base = firstBase; base >= 2; --base) {
      terms.add(new Z(Integer.toString(number, base)));
    }
    terms.add(Z.TEN.pow(number).subtract(1).divide(9));
    return terms;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param number integer to represent
   * @param firstBase initial radix
   */
  public DescendingBases(final int offset, final int number, final int firstBase) {
    super(offset, FINITE, expansions(number, firstBase));
  }
}
