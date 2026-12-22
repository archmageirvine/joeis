package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129505 Number of permutations of 2n-1 objects with exactly n cycles.
 * @author Gregory Morse
 */
public class A129505 extends LambdaSequence {

  /** Construct the sequence. */
  public A129505() {
    super(1, n -> Functions.STIRLING1.z(Z.TWO.multiply(n).subtract(1), Z.valueOf(n)).abs());
  }
}
