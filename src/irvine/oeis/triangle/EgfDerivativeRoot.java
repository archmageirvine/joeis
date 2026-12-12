package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.memory.MemorySequence;

/**
 * An EGF whose derivative is one plus a fixed self-iterate, or its exponential.
 * @author Gregory Morse
 */
public class EgfDerivativeRoot extends MemorySequence {

  private final int mOrder;
  private final EgfSubstitutionArray mDerivative;

  /**
   * Construct the positive-degree EGF coefficients with zero constant term.
   * @param order number of self-compositions
   * @param exponential use exp(B^order(x)) instead of 1+B^order(x)
   */
  public EgfDerivativeRoot(final int order, final boolean exponential) {
    super(1);
    mOrder = order;
    mDerivative = new EgfSubstitutionArray(0, 0, 0, new LambdaSequence(1, n -> a(Math.toIntExact(n))),
      n -> exponential || n == 1 ? Z.ONE : Z.ZERO);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    // At positive degrees the added constant 1 in the first case vanishes.
    // Degree n-1 of the derivative depends only on the already known terms.
    return n == 1 ? Z.ONE : mDerivative.matrixElement(n - 1, mOrder);
  }
}
