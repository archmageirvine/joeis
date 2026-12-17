package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A356431 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier that shares a factor with both a(n-1) and the number of divisors of a(n-1).
 * @author Gregory Morse
 */
public class A356431 extends GreedySharedFactors {

  /** Construct the sequence. */
  public A356431() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    return new Z[] {y, Functions.SIGMA0.z(y)};
  }
}
