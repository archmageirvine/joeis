package irvine.oeis.a165;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165819 a(n) = the smallest positive integer that, when written in binary, contains both binary n and binary 2n-1 as substrings.
 * @author Gregory Morse
 */
public class A165819 extends LambdaSequence {

  /** Construct the sequence. */
  public A165819() {
    super(1, n -> BinarySubwords.smallestContainingBoth(Z.valueOf(n), Z.valueOf(n).multiply2().subtract(1)));
  }
}
