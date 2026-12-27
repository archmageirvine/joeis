package irvine.oeis.a054;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A054345 Number of inequivalent sublattices of index n in a square lattice, where two sublattices are considered equivalent if one can be rotated to give the other.
 * @author Gregory Morse
 */
public class A054345 extends AbstractSequence {

  private final int mMod;
  private final boolean mReflect;
  private long mN;

  protected A054345(final int offset, final int mod, final boolean reflect) {
    super(offset);
    mMod = mod;
    mReflect = reflect;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A054345() {
    this(0, 4, false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Local factors in Zabolotskii's Dirichlet convolutions.
    final FactorSequence fs = Jaguar.factor(mN);
    Z total = Z.ONE;
    Z fixed = Z.ONE;
    int norm = 1;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final long r = p.mod(mMod);
      if (r == 1) {
        total = total.multiply(p.pow(e));
        fixed = fixed.multiply(2L * e + 1);
      } else {
        total = total.multiply(p.pow(e + 1).subtract(1).divide(p.subtract(1)));
        if (r == mMod - 1 && (e & 1) != 0) {
          norm = 0;
        }
        fixed = fixed.multiply(p.isEven() ? 2 * e + mMod - 4 : e + 1);
      }
    }
    final int order = mMod == 4 ? 2 : 3;
    final Z rotations = total.add((order - 1) * norm).divide(order);
    return mReflect ? rotations.add(fixed).divide2() : rotations;
  }
}
