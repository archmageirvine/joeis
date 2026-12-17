package irvine.oeis.a202;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.function.LongFunction;

/**
 * A202853 Triangle read by rows: T(n,k) is the number of k-matchings of the rooted tree having Matula-Goebel number n (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A202853 extends Sequence1 {

  private final LongFunction<Polynomial<Z>> mFunction;
  private final int mFirst;
  private long mN = 0;
  private Polynomial<Z> mRow;
  private int mK = 0;

  protected A202853(final int first, final LongFunction<Polynomial<Z>> function) {
    mFirst = first;
    mFunction = function;
  }

  /** Construct the sequence. */
  public A202853() {
    this(0, MatulaTreePolynomial.MATCHING::polynomial);
  }

  @Override
  public Z next() {
    if (mRow == null || mK > mRow.degree()) {
      mRow = mFunction.apply(++mN);
      mK = mFirst;
    }
    return mRow.coeff(mK++);
  }
}
