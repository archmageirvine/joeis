package irvine.oeis.triangle;

import irvine.oeis.LambdaSequence;

/**
 * A column of an array with direct coordinate access.
 * @author Gregory Morse
 */
public class DirectArrayColumnSequence extends LambdaSequence {

  /**
   * Construct the column.
   * @param offset first sequence index
   * @param array source array
   * @param column fixed column index
   */
  protected DirectArrayColumnSequence(final int offset, final DirectArray array, final long column) {
    super(offset, n -> array.a(n, column));
  }
}
