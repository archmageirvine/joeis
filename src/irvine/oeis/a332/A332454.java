package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006666;

/**
 * A332454 Starting from sigma(n)+1, number of halving steps to reach 1 in '3x+1' problem, or -1 if this never happens.
 * @author Gregory Morse
 */
public class A332454 extends LambdaSequence {

  /** Construct the sequence. */
  public A332454() {
    this(DirectSequence.forceCreate(1, new A006666()));
  }

  private A332454(final DirectSequence a006666) {
    super(1, n -> a006666.a(Functions.SIGMA1.z(Z.valueOf(n)).add(1)));
  }
}
