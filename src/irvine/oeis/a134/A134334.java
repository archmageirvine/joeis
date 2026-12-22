package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134334 Numbers which are not divisible by the number of their prime factors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A134334 extends FilterSequence {

  /** Construct the sequence. */
  public A134334() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !n.mod(Functions.BIG_OMEGA.z(n)).equals(Z.valueOf(0)));
  }
}
