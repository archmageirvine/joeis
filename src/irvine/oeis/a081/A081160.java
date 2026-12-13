package irvine.oeis.a081;

import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.LambdaSequence;

/**
 * A081160
 * @author Gregory Morse
 */
public class A081160 extends LambdaSequence {

  /** Construct the sequence. */
  public A081160() {
    this(false);
  }

  /**
   * Choose the index progression.
   * @param odd whether to restrict to odd indices
   */
  protected A081160(final boolean odd) {
    super(0, n -> CatalanFixedCycles.planePair(Math.toIntExact(odd ? 2 * n + 1 : n)));
  }
}
