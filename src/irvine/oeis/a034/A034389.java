package irvine.oeis.a034;

import irvine.math.group.Monster;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A034389 Multiplicity of highest weight (or singular) vectors associated with character chi_1 of Monster module.
 * @author Sean A. Irvine
 */
public class A034389 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mConjugacyClass;
  private final Polynomial<Z> mHeadCharacters = RING.empty();
  private int mN = -1;

  protected A034389(final int conjugacyClass) {
    mConjugacyClass = conjugacyClass;
  }

  /** Construct the sequence. */
  public A034389() {
    this(1);
  }

  // Paired classes have equal centralizers and McKay-Thompson series.
  // Hence only the sum of their character values matters. For the
  // following pairs the integer entries in monster-chi.dat do not sum
  // to the Galois trace. Apply the difference once, on the first class.
  // Source: GAP CTblLib, ctomonst.tbl, ordinary table of M (Atlas order).
  private int traceCorrection(final int j) {
    switch (mConjugacyClass) {
      case 44:
      case 45:
        return j == 121 || j == 172 ? -1 : 0; // 39CD, 78BC
      case 47:
      case 48:
        return j == 193 ? -1 : 0; // 119AB
      case 71:
      case 72:
        return j == 177 ? -1 : 0; // 87AB
      case 84:
        return j == 135 || j == 137 || j == 165 || j == 181 ? -3 : 0; // 46AB, 46CD, 69AB, 92AB
      case 85:
      case 86:
        return j == 137 ? -3 : 0; // 46CD
      case 89:
      case 90:
        return j == 187 ? -1 : 0; // 95AB
      case 99:
      case 100:
        return j == 121 ? -1 : j == 172 ? 1 : 0; // 39CD, 78BC
      default:
        return 0;
    }
  }

  private void stepHeadCharacters(final int n) {
    Z r = Z.ZERO;
    for (int j = 1; j <= Monster.NUMBER_CONJUCACY_CLASSES; ++j) {
      r = r.add(Monster.ORDER.divide(Monster.centralizerOrder(j)).multiply(Monster.chi(mConjugacyClass, j).add(traceCorrection(j))).multiply(Monster.mckayThompson(j).a(n)));
    }
    final Z[] qr = r.divideAndRemainder(Monster.ORDER);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral character multiplicity");
    }
    mHeadCharacters.add(qr[0]);
  }

  @Override
  public Z next() {
    stepHeadCharacters(++mN);
    return RING.multiply(mHeadCharacters, RING.eta(RING.x(), mN), mN).coeff(mN);
  }
}
