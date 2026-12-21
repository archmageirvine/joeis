package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A382751 Numbers k for which the 3-adic valuation A007949(k) == 0 (mod 3).
 * @author Gregory Morse
 */
public class A382751 extends FilterSequence {

  /** Construct the sequence. */
  public A382751() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.VALUATION.z(n, Z.valueOf(3)).mod(Z.valueOf(3)).equals(Z.valueOf(0)));
  }
}
