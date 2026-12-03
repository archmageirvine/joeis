package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a002.A002808;
import irvine.oeis.memory.SequenceOrdinals;

/**
 * Bijections recursively pairing the ordinals in two partitions of the integers greater than one.
 * @author Gregory Morse
 */
public class PairedOrdinalPermutation extends AbstractSequence implements DirectSequence {

  /** Pairs of complementary indexed classes. */
  protected enum Alphabet {
    /** Binary irreducibles, then binary reducibles. */
    POLYNOMIAL,
    /** Primes, then composites. */
    PRIME,
    /** Even, then odd. */
    PARITY,
    /** Odd, then even. */
    SWAPPED_PARITY,
    /** Odious, then evil. */
    POPCOUNT,
    /** Negative, then positive balanced-ternary values. */
    TERNARY
  }

  private static final class Partition {
    private final Alphabet mAlphabet;
    private SequenceOrdinals mFirst;
    private SequenceOrdinals mSecond;

    private Partition(final Alphabet alphabet) {
      mAlphabet = alphabet;
      switch (alphabet) {
        case POLYNOMIAL:
          mFirst = new SequenceOrdinals(new BinaryIrreducibleSequence());
          break;
        case PRIME:
          mFirst = new SequenceOrdinals(new A000040());
          mSecond = new SequenceOrdinals(new A002808());
          break;
        default:
          break;
      }
    }

    private boolean first(final Z n) {
      switch (mAlphabet) {
        case POLYNOMIAL:
          return BinaryPolynomial.isIrreducible(n);
        case PRIME:
          return Predicates.PRIME.is(n);
        case POPCOUNT:
          return (n.bitCount() & 1) == 1;
        case TERNARY:
          return BalancedTernaryCode.decode(n).signum() < 0;
        case SWAPPED_PARITY:
          return n.isOdd();
        default:
          return n.isEven();
      }
    }

    private Z ordinal(final boolean first, final Z n) {
      if (mAlphabet == Alphabet.TERNARY) {
        final Z signed = BalancedTernaryCode.decode(n);
        return signed.signum() < 0 ? signed.negate() : signed.subtract(1);
      }
      if (mAlphabet == Alphabet.POLYNOMIAL) {
        final Z irreducibles = mFirst.count(n);
        return first ? irreducibles : n.subtract(1).subtract(irreducibles);
      }
      if (mAlphabet == Alphabet.PRIME && n.bitLength() > 16) {
        final Z primes = Z.valueOf(PrimeCountSieve.count(n.longValueExact()));
        return first ? primes : n.subtract(1).subtract(primes);
      }
      return mFirst == null ? n.divide2() : (first ? mFirst : mSecond).count(n);
    }

    private static Z select(Z lo, Z hi, final Z ordinal, final Function<Z, Z> rank) {
      while (lo.compareTo(hi) < 0) {
        final Z mid = lo.add(hi).divide2();
        if (rank.apply(mid).compareTo(ordinal) < 0) {
          lo = mid.add(1);
        } else {
          hi = mid;
        }
      }
      return lo;
    }

    private Z primeOrComposite(final boolean first, final Z ordinal) {
      if (ordinal.bitLength() <= 16) {
        return (first ? mFirst : mSecond).at(ordinal);
      }
      Z lo = ordinal.add(1);
      Z hi = lo.multiply2();
      while (ordinal(first, hi).compareTo(ordinal) < 0) {
        lo = hi.add(1);
        hi = hi.multiply2();
      }
      return select(lo, hi, ordinal, n -> ordinal(first, n));
    }

    private Z value(final boolean first, final Z ordinal) {
      switch (mAlphabet) {
        case TERNARY:
          return BalancedTernaryCode.encode(first ? ordinal.negate() : ordinal.add(1));
        case PARITY:
        case SWAPPED_PARITY:
          return ordinal.multiply2().add(first == (mAlphabet == Alphabet.PARITY) ? 0 : 1);
        case POPCOUNT:
          // Exactly one of 2k and 2k+1 has odd population count.
          return ordinal.multiply2().add(first == ((ordinal.bitCount() & 1) == 1) ? 0 : 1);
        case POLYNOMIAL:
          // The ordinal-th even number >= 4 bounds the reducible polynomial code.
          final Z lo = ordinal.add(1);
          return first ? mFirst.at(ordinal) : select(lo, lo.multiply2(), ordinal, n -> ordinal(false, n));
        case PRIME:
          return primeOrComposite(first, ordinal);
        default:
          throw new IllegalStateException(mAlphabet.name());
      }
    }
  }

  private final Partition mSource;
  private final Partition mTarget;
  private final Map<Z, Z> mValues = new HashMap<>();
  private Z mN;

  /**
   * Construct the permutation.
   * @param offset sequence offset
   * @param source source partition
   * @param target target partition
   */
  protected PairedOrdinalPermutation(final int offset, final Alphabet source, final Alphabet target) {
    super(offset);
    mSource = new Partition(source);
    mTarget = new Partition(target);
    mN = Z.valueOf(offset - 1L);
  }

  @Override
  public Z a(final Z n) {
    if (n.compareTo(Z.ONE) <= 0) {
      return n;
    }
    Z result = mValues.get(n);
    if (result == null) {
      final boolean first = mSource.first(n);
      result = mTarget.value(first, a(mSource.ordinal(first, n)));
      mValues.put(n, result);
    }
    return result;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
