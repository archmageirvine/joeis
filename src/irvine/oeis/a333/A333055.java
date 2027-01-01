package irvine.oeis.a333;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005237;

/**
 * A333055 Numbers k such that k and k+1 have different (ordered) prime signatures and d(k) = d(k+1), where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A333055 extends FilterSequence {

  /** Construct the sequence. */
  public A333055() {
    super(1, new A005237(), n -> !Arrays.equals(FactorUtils.sortedPrimeSignature(n), FactorUtils.sortedPrimeSignature(n.add(1))));
  }
}
