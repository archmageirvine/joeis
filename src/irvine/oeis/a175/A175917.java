package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175917 Convert n to binary. NOR each respective digit of binary n and binary A030101(n), where A030101(n) is the reversal of the order of the digits in the binary representation of n (given in decimal). a(n) is the decimal value of the result.
 * @author Gregory Morse
 */
public class A175917 extends LambdaSequence {

  /** Construct the sequence. */
  public A175917() {
    super(0, n -> Z.ONE.shiftLeft(Long.SIZE - Long.numberOfLeadingZeros(n)).subtract(1).xor(Z.valueOf(n).or(Functions.REVERSE.z(2, n))));
  }
}
