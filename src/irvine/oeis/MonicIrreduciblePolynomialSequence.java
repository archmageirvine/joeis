package irvine.oeis;

import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * Numbers of monic irreducible polynomials over finite fields.
 * @author Gregory Morse
 */
public class MonicIrreduciblePolynomialSequence extends AbstractSequence {

  private final Sequence mDegrees;
  private final int mDegree;
  private final IntUnaryOperator mVariables;
  private final IntFunction<Z> mField;
  private int mN;

  /**
   * Construct the counts by degree for one polynomial ring.
   * @param variables number of variables
   * @param field field size
   * @param constant degree-zero convention
   */
  protected MonicIrreduciblePolynomialSequence(final int variables, final int field, final int constant) {
    super(0);
    mDegrees = new InverseEulerTransform(0, monic(variables, Z.valueOf(field)), 0, constant);
    mDegree = 0;
    mVariables = null;
    mField = null;
  }

  /**
   * Construct the degree count for a family of polynomial rings.
   * @param degree total degree
   * @param variables number of variables as a function of the index
   * @param field field size as a function of the index
   */
  protected MonicIrreduciblePolynomialSequence(final int degree, final IntUnaryOperator variables, final IntFunction<Z> field) {
    super(1);
    mDegrees = null;
    mDegree = degree;
    mVariables = variables;
    mField = field;
  }

  private static Sequence monic(final int variables, final Z field) {
    return new Sequence1() {
      private final Z mUnits = field.subtract(1);
      private int mD;
      private Z mPrevious = field;

      @Override
      public Z next() {
        // Count all polynomials of exact total degree, then quotient by nonzero scalars.
        final Z next = field.pow(Binomial.binomial((long) ++mD + variables, variables));
        final Z result = next.subtract(mPrevious).divide(mUnits);
        mPrevious = next;
        return result;
      }
    };
  }

  @Override
  public Z next() {
    // Unique factorization makes the monic counts the Euler transform of the irreducible counts.
    if (mDegrees != null) {
      return mDegrees.next();
    }
    ++mN;
    return new InverseEulerTransform(1, monic(mVariables.applyAsInt(mN), mField.apply(mN))).skip(mDegree - 1).next();
  }
}
