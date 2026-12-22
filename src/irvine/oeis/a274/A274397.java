package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A274397 Positive integers m such that sigma(m) is divisible by 5.
 * @author Gregory Morse
 */
public class A274397 extends FilterSequence {

  /** Construct the sequence. */
  public A274397() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(Z.valueOf(5)).equals(Z.valueOf(0)));
  }
}
