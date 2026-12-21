package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A323521 Numbers whose number of prime factors counted with multiplicity (A001222) is not a perfect square.
 * @author Gregory Morse
 */
public class A323521 extends FilterSequence {

  /** Construct the sequence. */
  public A323521() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Functions.BIG_OMEGA.z(n).isSquare());
  }
}
