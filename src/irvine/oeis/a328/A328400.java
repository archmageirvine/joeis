package irvine.oeis.a328;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328400 Smallest number with the same set of distinct prime exponents as n.
 * @author Gregory Morse
 */
public class A328400 extends LambdaSequence {

  /** Construct the sequence. */
  public A328400() {
    super(1, n -> FactorUtils.signatureToZ(Arrays.stream(FactorUtils.primeSignature(Z.valueOf(n))).distinct().sorted().toArray()));
  }
}
