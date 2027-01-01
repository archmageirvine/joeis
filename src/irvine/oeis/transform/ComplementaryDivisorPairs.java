package irvine.oeis.transform;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * Count complementary divisor pairs by the prime exponents of their product.
 * @author Gregory Morse
 */
public class ComplementaryDivisorPairs extends Sequence1 {

  /** Pair conditions. */
  protected enum Kind {
    INCOMPARABLE, INCOMPARABLE_SUPPORTS, NESTED_SUPPORTS, COREFUL, TWO_CUBES, STRICT_SUPPORT, NONCOREFUL
  }

  /** Which part of a record to return. */
  protected enum Record {
    INDEX, VALUE
  }

  private final Sequence mSource;
  private final Kind mKind;
  private final Record mRecord;
  private Z mMax = Z.ZERO;

  protected ComplementaryDivisorPairs(final Sequence source, final Kind kind) {
    mSource = source;
    mKind = kind;
    mRecord = null;
  }

  protected ComplementaryDivisorPairs(final Kind kind, final Record record) {
    // Only the least integer of each prime signature can set a record.
    mSource = new A025487();
    mKind = kind;
    mRecord = record;
  }

  private Z count(final Z n) {
    if (n.isOne()) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z all = Z.ONE;
    Z full = Z.ONE;
    Z both = Z.ONE;
    Z divides = Z.ONE;
    Z core = Z.ONE;
    boolean square = true;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      all = all.multiply(e + 1);
      full = full.multiply(e);
      both = both.multiply(e - 1);
      divides = divides.multiply(e / 2 + 1);
      core = core.multiply(e / 2);
      square &= (e & 1) == 0;
    }
    // A split i + (e-i) gives divisibility when i <= e/2 at every prime.
    // Full support on a specified side requires i > 0, on both sides 0 < i < e.
    final Z shared = all.subtract(Z.ONE.shiftLeft(fs.omega()));
    final Z incomparable = shared.add(square ? 1 : 0).divide2().subtract(divides).add(1);
    final Z separate = shared.subtract(full.multiply2()).add(both).divide2().add(1);
    final Z equalSupport = both.add(square ? 1 : 0).divide2().subtract(core);
    switch (mKind) {
      case INCOMPARABLE:
        return incomparable;
      case INCOMPARABLE_SUPPORTS:
        return separate;
      case NESTED_SUPPORTS:
        return incomparable.subtract(separate).subtract(equalSupport);
      case TWO_CUBES:
        return equalSupport;
      case COREFUL:
        return core.isZero() ? Z.ZERO : core.subtract(square ? 1 : 0);
      case STRICT_SUPPORT:
        return divides.subtract(core).subtract(1);
      case NONCOREFUL:
        return shared.subtract(both).divide2();
      default:
        throw new IllegalStateException();
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mSource.next();
      final Z value = count(n);
      if (mRecord == null) {
        return value;
      }
      if (value.compareTo(mMax) > 0) {
        mMax = value;
        return mRecord == Record.INDEX ? n : value;
      }
    }
  }
}
