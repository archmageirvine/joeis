package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A173481 a(n) = the smallest number ending in n zeros divisible by n.
 * @author Gregory Morse
 */
public class A173481 extends LambdaSequence {

  /** Construct the sequence. */
  public A173481() {
    super(1, n -> Z.valueOf(n).lcm(Z.valueOf(10).pow((long) n)));
  }
}
