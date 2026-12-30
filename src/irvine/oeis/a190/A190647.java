package irvine.oeis.a190;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.GuardedContinuedFractionSequence;

/**
 * A190647 Continued fraction expansion of Sum_{k&gt;=1} (-1)^k/Fibonacci(k)^2.
 * @author Gregory Morse
 */
public class A190647 extends GuardedContinuedFractionSequence {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A190647() {
    super(0, CR.ONE.subtract(new A190648().getCR()));
  }

  @Override
  public Z next() {
    final Z t = super.next();
    if (mFirst) {
      mFirst = false;
      return t.subtract(1);
    }
    return t;
  }
}
