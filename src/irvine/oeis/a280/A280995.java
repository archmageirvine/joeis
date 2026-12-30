package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280995 a(n) is the number produced when n is converted to binary reflected Gray code, the binary digits are reversed and the code is converted back to decimal.
 * @author Gregory Morse
 */
public class A280995 extends LambdaSequence {

  /** Construct the sequence. */
  public A280995() {
    super(0, n -> new Z(new StringBuilder(Functions.GRAY_ENCODE.z(n).toString(2)).reverse().toString(), 2));
  }
}
