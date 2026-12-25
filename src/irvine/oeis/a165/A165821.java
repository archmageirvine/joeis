package irvine.oeis.a165;

import irvine.math.BinarySubwords;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165821 a(n) = the smallest positive integer that, when written in binary, contains both binary n and the binary representation of the n-th prime as substrings.
 * @author Gregory Morse
 */
public class A165821 extends LambdaSequence {

  /** Construct the sequence. */
  public A165821() {
    super(1, n -> BinarySubwords.smallestContainingBoth(Z.valueOf(n), Functions.PRIME.z(n)));
  }
}
