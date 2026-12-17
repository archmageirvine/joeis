package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A358176 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that shares a factor with sigma(a(n-1)).
 * @author Gregory Morse
 */
public class A358176 extends GreedySharedFactors {

  /** Construct the sequence. */
  public A358176() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    return new Z[] {Functions.SIGMA1.z(y)};
  }
}
