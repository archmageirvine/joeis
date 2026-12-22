package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A372629 Prime numbers whose sum of digits is a palindrome.
 * @author Gregory Morse
 */
public class A372629 extends FilterSequence {

  /** Construct the sequence. */
  public A372629() {
    super(1, new A000040(), n ->
      Functions.REVERSE.z(10, Functions.DIGIT_SUM.z(10, n)).equals(Functions.DIGIT_SUM.z(10, n)));
  }
}
