package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A263928 Integers m such that sigma(m)^2 is divisible by m.
 * @author Gregory Morse
 */
public class A263928 extends FilterSequence {

  /** Construct the sequence. */
  public A263928() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).pow(2).mod(n).equals(Z.valueOf(0)));
  }
}
