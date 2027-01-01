package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380934 Elias delta encoding of n converted from base 2 to integer.
 * @author Gregory Morse
 */
public class A380934 extends LambdaSequence {

  /** Construct the sequence. */
  public A380934() {
    super(1, n -> {
      final int len = Long.SIZE - Long.numberOfLeadingZeros(n);
      return Z.valueOf(len).shiftLeft(len - 1).add(n - Long.highestOneBit(n));
    });
  }
}
