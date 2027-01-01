package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A345356 Numbers k coprime to 30 such that ceiling(sqrt(k))^2 - k is a square.
 * @author Gregory Morse
 */
public class A345356 extends FilterSequence {

  /** Construct the sequence. */
  public A345356() {
    super(1, new A000027(), k -> k.gcd(Z.valueOf(30)).isOne() && Functions.CEIL_SQRT.z(k).square().subtract(k).isSquare());
  }
}
