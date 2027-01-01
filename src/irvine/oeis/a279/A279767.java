package irvine.oeis.a279;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A279767 Numbers m such that m and m+2 have the same prime signature.
 * @author Gregory Morse
 */
public class A279767 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A279767() {
    super(1, 1, n -> Arrays.equals(FactorUtils.sortedPrimeSignature(Z.valueOf(n)), FactorUtils.sortedPrimeSignature(Z.valueOf(n + 2))));
  }
}
