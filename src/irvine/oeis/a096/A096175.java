package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096175 Numbers k such that k^3-1 is an odd semiprime.
 * @author Gregory Morse
 */
public class A096175 extends FilterSequence {

  /** Construct the sequence. */
  public A096175() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(2)), n -> Functions.BIG_OMEGA.z(n.pow(3).subtract(1)).equals(Z.valueOf(2)));
  }
}
