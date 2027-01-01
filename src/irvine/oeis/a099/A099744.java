package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A099744 Palindromes n such that 10n01 is a prime.
 * @author Gregory Morse
 */
public class A099744 extends FilterSequence {

  /** Construct the sequence. */
  public A099744() {
    super(1, new A002113(), n -> n.signum() > 0 && Z.TEN.pow(Functions.DIGIT_LENGTH.i(n) + 3).add(n.multiply(100)).add(1).isProbablePrime());
  }
}
