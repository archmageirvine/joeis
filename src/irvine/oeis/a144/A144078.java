package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A144078 a(n) = the number of digits in the binary representation of n that differ from the corresponding digit in the binary reversal of n. (I.e., a(n) = number of 1's in n XOR A030101(n).).
 * @author Gregory Morse
 */
public class A144078 extends LambdaSequence {

  /** Construct the sequence. */
  public A144078() {
    super(1, n -> Z.valueOf(Z.valueOf(n).xor(Functions.REVERSE.z(2, n)).bitCount()));
  }
}
