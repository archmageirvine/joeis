package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081162
 * @author Gregory Morse
 */
public class A081162 extends LambdaSequence {

  /** Construct the sequence. */
  public A081162() {
    this(false);
  }

  /**
   * Choose the index progression.
   * @param odd whether to restrict to odd indices
   */
  protected A081162(final boolean odd) {
    super(0, n -> CatalanFixedCycles.binaryPair(Math.toIntExact(odd ? 2 * n + 1 : n)));
  }
}
