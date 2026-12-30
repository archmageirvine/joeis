package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A332878 a(1)=1; a(n+1) is the smallest number not yet seen in the sequence which is divisible by 1 + Omega(a(n)).
 * @author Gregory Morse
 */
public class A332878 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A332878() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.BIG_OMEGA.z(j).add(1));
  }
}
