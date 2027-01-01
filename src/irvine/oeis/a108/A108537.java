package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A108537 Concatenation of palindrome k and its 10's complement is prime.
 * @author Gregory Morse
 */
public class A108537 extends FilterSequence {

  /** Construct the sequence. */
  public A108537() {
    super(1, new A002113(), n -> {
      final Z r = Z.TEN.pow(Functions.DIGIT_LENGTH.i(n)).subtract(n);
      return new Z(n.toString() + r).isProbablePrime();
    });
  }
}
