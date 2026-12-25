package irvine.oeis.a145;

import irvine.math.BinarySubwords;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A145653 a(n) = the length of the longest substring of digits that occurs both in the binary representation of the n-th prime and in the binary representation of the (n+1)th prime.
 * @author Gregory Morse
 */
public class A145653 extends LambdaSequence {

  /** Construct the sequence. */
  public A145653() {
    super(1, n -> Z.valueOf(BinarySubwords.commonLength(Functions.PRIME.z(n).toString(2),
      Functions.PRIME.z(n + 1).toString(2))));
  }
}
