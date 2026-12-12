package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * Counts of normalized irreducible polynomials over a finite field by total degree.
 * @author Gregory Morse
 */
public class MultivariateIrreduciblePolynomialSequence extends InverseEulerTransform {

  /**
   * Choose the field and the number of variables.
   * @param field field size
   * @param variables number of variables
   */
  protected MultivariateIrreduciblePolynomialSequence(final int field, final int variables) {
    // Unique factorization makes the all-polynomial counts the Euler transform.
    super(0, new Sequence1() {
      private long mDegree = 0;
      private Z mPrevious = Z.valueOf(field);

      @Override
      public Z next() {
        // There are binomial(n+r,r) monomials of total degree at most n.
        final Z current = Z.valueOf(field).pow(Functions.BINOMIAL.z(++mDegree + variables, variables));
        final Z exact = current.subtract(mPrevious).divide(field - 1);
        mPrevious = current;
        return exact;
      }
    }, 0, Z.ONE); // The conventional degree-zero term.
  }
}
