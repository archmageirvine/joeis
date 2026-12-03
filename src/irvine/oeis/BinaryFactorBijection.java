package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a014.A014580;
import irvine.oeis.a091.A091209;
import irvine.oeis.a091.A091214;
import irvine.oeis.memory.SequenceOrdinals;

/**
 * Factorization-preserving maps between integers and encoded binary polynomials.
 * @author Gregory Morse
 */
public class BinaryFactorBijection extends Sequence0 implements DirectSequence {

  /** Choice of correspondence between factor codes and exponents. */
  protected enum Rule {
    /** Pair irreducibles by rank, holding exponents fixed. */
    RANK,
    /** Recurse on factor ranks. */
    RECURSIVE_RANK,
    /** Recurse on exponents. */
    EXPONENT,
    /** Recurse on exponents, shifting those of all but the largest factor. */
    SHIFTED_EXPONENT,
    /** Recurse on both factor ranks and exponents. */
    BOTH,
    /** Fix common irreducibles and pair the remaining factors by rank. */
    COMMON
  }

  private final boolean mToPolynomial;
  private final Rule mRule;
  private final SequenceOrdinals mPrimes = new SequenceOrdinals(new A000040());
  private final SequenceOrdinals mIrreducibles = new SequenceOrdinals(new A014580());
  private final SequenceOrdinals mPrimeOnly;
  private final SequenceOrdinals mPolynomialOnly;
  private final Map<Z, Z> mCache = new HashMap<>();
  private Z mN = Z.NEG_ONE;

  /**
   * Construct a bijection.
   * @param toPolynomial true for the map from integers to encoded polynomials
   * @param rule correspondence to use
   */
  protected BinaryFactorBijection(final boolean toPolynomial, final Rule rule) {
    mToPolynomial = toPolynomial;
    mRule = rule;
    mPrimeOnly = rule == Rule.COMMON ? new SequenceOrdinals(new A091209()) : null;
    mPolynomialOnly = rule == Rule.COMMON ? new SequenceOrdinals(new A091214()) : null;
  }

  private Z factorImage(final Z p) {
    if (mRule == Rule.COMMON) {
      if (mToPolynomial ? BinaryPolynomial.isIrreducible(p) : Predicates.PRIME.is(p)) {
        return p;
      }
      return mToPolynomial ? mPolynomialOnly.at(mPrimeOnly.count(p)) : mPrimeOnly.at(mPolynomialOnly.count(p));
    }
    final Z ordinal = mToPolynomial ? mPrimes.count(p) : mIrreducibles.count(p);
    final Z index = mRule == Rule.RECURSIVE_RANK || mRule == Rule.BOTH ? a(ordinal) : ordinal;
    return mToPolynomial ? mIrreducibles.at(index) : mPrimes.at(index);
  }

  private Z exponentImage(final int exponent, final boolean largest) {
    switch (mRule) {
      case EXPONENT:
      case BOTH:
        return a(exponent);
      case SHIFTED_EXPONENT:
        return largest ? a(exponent) : a(exponent + 1L).subtract(1);
      default:
        return Z.valueOf(exponent);
    }
  }

  private static Z polynomialPower(Z base, Z exponent) {
    Z result = Z.ONE;
    while (!exponent.isZero()) {
      if (exponent.isOdd()) {
        result = BinaryPolynomial.multiply(result, base);
      }
      exponent = exponent.divide2();
      if (!exponent.isZero()) {
        base = BinaryPolynomial.multiply(base, base);
      }
    }
    return result;
  }

  private Z compute(final Z n) {
    final TreeMap<Z, Integer> factors = new TreeMap<>();
    if (mToPolynomial) {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        factors.put(p, fs.getExponent(p));
      }
    } else {
      factors.putAll(BinaryPolynomial.factor(n));
    }
    Z result = Z.ONE;
    final Z largest = factors.lastKey();
    for (final Map.Entry<Z, Integer> entry : factors.entrySet()) {
      final Z p = factorImage(entry.getKey());
      final Z e = exponentImage(entry.getValue(), largest.equals(entry.getKey()));
      result = mToPolynomial ? BinaryPolynomial.multiply(result, polynomialPower(p, e)) : result.multiply(p.pow(e));
    }
    return result;
  }

  @Override
  public Z a(final Z n) {
    if (n.compareTo(Z.ONE) <= 0) {
      return n;
    }
    // Recursive arguments are smaller factor ordinals or exponents.
    Z result = mCache.get(n);
    if (result == null) {
      result = compute(n);
      mCache.put(n, result);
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
