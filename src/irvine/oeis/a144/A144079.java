package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A144079 a(n) = the number of digits in the binary representation of n that equal the corresponding digit in the binary reversal of n. (I.e., a(n) = number of 0's in n XOR A030101(n).).
 * @author Gregory Morse
 */
public class A144079 extends LambdaSequence {

  /** Construct the sequence. */
  public A144079() {
    super(1, n -> Z.valueOf(Long.SIZE - Long.numberOfLeadingZeros(n) - Z.valueOf(n).xor(Functions.REVERSE.z(2, n)).bitCount()));
  }
}
