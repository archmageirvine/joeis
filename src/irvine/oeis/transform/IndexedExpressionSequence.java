package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * An indexed expression of other sequences.
 * @author Gregory Morse
 */
public class IndexedExpressionSequence extends LambdaSequence {

  /** Expression in the index and the referenced sequences. */
  @FunctionalInterface
  public interface Expression {
    /**
     * Evaluate the expression.
     * @param n index
     * @param sources cached source sequences
     * @return the result
     */
    Z evaluate(long n, MemorySequence[] sources);
  }

  /**
   * Bind an expression to its independently indexed sources.
   * @param offset first sequence index
   * @param expression formula to evaluate
   * @param sources sources at their published offsets
   */
  protected IndexedExpressionSequence(final int offset, final Expression expression, final MemorySequence... sources) {
    super(offset, n -> expression.evaluate(n, sources));
  }

  /**
   * Cache a source without relying on the internal offset of its implementation.
   * @param offset expected public offset
   * @param sequence source sequence
   * @return cache indexed from the supplied offset
   */
  protected static MemorySequence source(final int offset, final Sequence sequence) {
    if (sequence.getOffset() != offset) {
      throw new IllegalArgumentException("Unexpected source offset");
    }
    return new MemorySequence(offset) {
      @Override
      protected Z computeNext() {
        return sequence.next();
      }
    };
  }
}
