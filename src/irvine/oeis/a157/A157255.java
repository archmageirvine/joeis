package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157255 a(n) = sigma_(n^n)(n).
 * @author Georg Fischer
 */
public class A157255 extends LambdaSequence {

  /** Construct the sequence. */
  public A157255() {
    super(1, n -> Functions.SIGMA.z(Z.valueOf(n).pow(n).longValueExact(), n));
  }
}
