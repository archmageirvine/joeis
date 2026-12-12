package irvine.oeis.a136;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.a124.A124010;

/**
 * A136568
 * @author Gregory Morse
 */
public class A136568 extends A124010 {

  /** Construct the sequence. */
  public A136568() {
    super(1);
  }

  @Override
  protected Z[] row(final long n) {
    return Arrays.stream(FactorUtils.sortedPrimeSignature(Z.valueOf(n))).distinct().mapToObj(Z::valueOf).toArray(Z[]::new);
  }
}
