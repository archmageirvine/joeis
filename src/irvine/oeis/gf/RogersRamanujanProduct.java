package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * Coefficients of a product of two dilated Rogers-Ramanujan functions.
 * @author Gregory Morse
 */
public class RogersRamanujanProduct extends EulerTransform {

  private static int multiplicity(final long n, final int scale, final int residue) {
    if (n % scale != 0) {
      return 0;
    }
    final long r = n / scale % 5;
    return r == residue || r == 5 - residue ? 1 : 0;
  }

  /**
   * Construct the Euler product using residues 1 and 4 for G, or 2 and 3 for H.
   * @param offset first sequence index
   * @param firstScale first dilation
   * @param firstResidue first pair's smaller residue
   * @param secondScale second dilation
   * @param secondResidue second pair's smaller residue
   */
  protected RogersRamanujanProduct(final int offset, final int firstScale, final int firstResidue,
                                 final int secondScale, final int secondResidue) {
    super(offset, new LambdaSequence(1, n -> Z.valueOf(multiplicity(n, firstScale, firstResidue)
      + multiplicity(n, secondScale, secondResidue))), Z.ONE);
  }
}
