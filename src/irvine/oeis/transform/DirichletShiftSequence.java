package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A sequence obtained by shifting its iterated Dirichlet convolution.
 * @author Gregory Morse
 */
public class DirichletShiftSequence extends Sequence1 {

  private final int mShift;
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final Sequence mConvolution;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param shift number of initial ones and size of the shift
   * @param steps number of convolutions
   * @param square whether to convolve the previous result with itself
   */
  public DirichletShiftSequence(final int shift, final int steps, final boolean square) {
    mShift = shift;
    Sequence convolution = terms();
    for (int k = 0; k < steps; ++k) {
      convolution = square ? new DirichletConvolutionSequence(convolution, 1)
        : new DirichletConvolutionSequence(convolution, 1, terms(), 1);
    }
    mConvolution = convolution;
  }

  private Sequence terms() {
    return new LambdaSequence(1, n -> mTerms.get(Math.toIntExact(n) - 1));
  }

  private Z term(final int n) {
    while (mTerms.size() < n) {
      // The convolution reads only terms up to n - mShift.
      mTerms.add(mTerms.size() < mShift ? Z.ONE : mConvolution.next());
    }
    return mTerms.get(n - 1);
  }

  @Override
  public Z next() {
    return term(++mN);
  }

  /**
   * Array in which the convolution shift or depth is determined by the column.
   */
  public static final class Table extends MemoryFunctionInt2<Z> {

    private final Map<Integer, DirichletShiftSequence> mColumns = new HashMap<>();
    private final boolean mVaryShift;
    private final boolean mSquare;

    /**
     * Construct an array of Dirichlet shift sequences.
     * @param varyShift whether to vary the shift instead of the convolution depth
     * @param square whether to convolve the previous result with itself
     */
    public Table(final boolean varyShift, final boolean square) {
      mVaryShift = varyShift;
      mSquare = square;
    }

    @Override
    protected Z compute(final int n, final int k) {
      return mColumns.computeIfAbsent(k, col -> new DirichletShiftSequence(mVaryShift ? col : 1, mVaryShift ? 1 : col, mSquare)).term(n);
    }
  }
}
