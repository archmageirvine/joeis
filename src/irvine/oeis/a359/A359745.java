package irvine.oeis.a359;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A359745 Numbers k such that k and k+1 have the same ordered prime signature.
 * @author Gregory Morse
 */
public class A359745 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359745() {
    super(1, 1, n -> Arrays.equals(FactorUtils.primeSignature(Z.valueOf(n)), FactorUtils.primeSignature(Z.valueOf(n + 1))));
  }
}
