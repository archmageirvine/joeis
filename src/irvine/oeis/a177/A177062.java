package irvine.oeis.a177;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A177062 Length of the longest common substring in binary representations of n and n^2.
 * @author Gregory Morse
 */
public class A177062 extends LambdaSequence {

  /** Construct the sequence. */
  public A177062() {
    super(1, n -> Z.valueOf(BinarySubwords.commonLength(Long.toBinaryString(n), Z.valueOf(n).square().toString(2))));
  }
}
