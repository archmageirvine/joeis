package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A173478 a(n) = the smallest number ending in n-1 zeros divisible by n.
 * @author Gregory Morse
 */
public class A173478 extends LambdaSequence {

  /** Construct the sequence. */
  public A173478() {
    super(1, n -> Z.valueOf(n).lcm(Z.valueOf(10).pow((long) n - 1L)));
  }
}
