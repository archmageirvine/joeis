package irvine.oeis.a122;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122953 a(n) = number of distinct positive integers represented in binary which are substrings of binary expansion of n.
 * @author Gregory Morse
 */
public class A122953 extends LambdaSequence {

  /** Construct the sequence. */
  public A122953() {
    super(1, n -> Z.valueOf(BinarySubwords.values(Long.toBinaryString(n)).tailSet(Z.ONE).size()));
  }
}
