package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A353388 Numbers k such that 2*k^2 + 29 is neither a prime nor a semiprime.
 * @author Gregory Morse
 */
public class A353388 extends FilterSequence {

  /** Construct the sequence. */
  public A353388() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.pow(2).multiply(2).add(29)).compareTo(Z.valueOf(3)) >= 0);
  }
}
