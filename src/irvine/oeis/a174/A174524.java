package irvine.oeis.a174;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * A174524 The total number of factors in unordered factorizations of A025487(n).
 * @author Gregory Morse
 */
public class A174524 extends Sequence1 {

  private final Sequence mNumbers = new A025487();
  private final Map<List<Integer>, Z> mCounts = new HashMap<>(Map.of(List.of(), Z.ONE));
  private final Map<Integer, Z> mDivisorCounts = new HashMap<>(Map.of(1, Z.ONE));
  private final Map<Integer, Z> mDivisorSums = new HashMap<>(Map.of(1, Z.ONE));

  private static boolean advance(final int[] vector, final List<Integer> limit) {
    for (int j = 0; j < vector.length; ++j) {
      if (vector[j] < limit.get(j)) {
        ++vector[j];
        return true;
      }
      vector[j] = 0;
    }
    return false;
  }

  private Z count(final List<Integer> exponents) {
    final Z cached = mCounts.get(exponents);
    if (cached != null) {
      return cached;
    }
    int degree = 0;
    for (final int e : exponents) {
      degree += e;
    }
    final Z count = convolution(exponents, false).divide(degree);
    mCounts.put(exponents, count);
    return count;
  }

  // The multiset generating product has one factor (1 - y*x^v)^(-1)
  // per nonzero exponent vector v. The y-derivative weights each
  // factorization by its number of factors. The degree derivative
  // computes the ordinary coefficient recursively.
  private Z convolution(final List<Integer> exponents, final boolean length) {
    Z total = Z.ZERO;
    final int[] vector = new int[exponents.size()];
    while (advance(vector, exponents)) {
      int gcd = 0;
      int degree = 0;
      final List<Integer> remainder = new ArrayList<>(vector.length);
      for (int j = 0; j < vector.length; ++j) {
        final int e = vector[j];
        gcd = Functions.GCD.i(gcd, e);
        degree += e;
        if (exponents.get(j) > e) {
          remainder.add(exponents.get(j) - e);
        }
      }
      Collections.sort(remainder);
      final Z weight = length
        ? mDivisorCounts.computeIfAbsent(gcd, d -> Functions.SIGMA0.z(d))
        : mDivisorSums.computeIfAbsent(gcd, d -> Functions.SIGMA1.z(d)).multiply(degree / gcd);
      total = total.add(count(remainder).multiply(weight));
    }
    return total;
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(mNumbers.next());
    final List<Integer> exponents = new ArrayList<>();
    Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).sorted().forEach(exponents::add);
    return convolution(exponents, true);
  }
}
