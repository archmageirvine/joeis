package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A271499 Positive numbers n such that the number of 1's in the binary expansion of n is not a power of 2.
 * @author Gregory Morse
 */
public class A271499 extends FilterSequence {

  /** Construct the sequence. */
  public A271499() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Z.valueOf(Z.valueOf(n.bitCount()).abs().bitCount()).equals(Z.valueOf(1)));
  }
}
