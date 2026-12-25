package irvine.oeis.a165;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165820 a(n) = the smallest positive integer that, when written in binary, contains both binary n and binary n^2 as substrings.
 * @author Gregory Morse
 */
public class A165820 extends LambdaSequence {

  /** Construct the sequence. */
  public A165820() {
    super(1, n -> BinarySubwords.smallestContainingBoth(Z.valueOf(n), Z.valueOf(n).square()));
  }
}
