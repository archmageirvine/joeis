package irvine.oeis.a378;

import irvine.math.group.TotientPreimages;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378506 The number of solutions to the equation phi(phi(x)) = n, where phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A378506 extends LambdaSequence {

  /** Construct the sequence. */
  public A378506() {
    super(1, n -> TotientPreimages.doubleTotientCount(Z.valueOf(n)));
  }
}
