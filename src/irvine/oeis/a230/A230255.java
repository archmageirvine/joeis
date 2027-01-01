package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006567;

/**
 * A230255 Emirps whose sum of digits is prime.
 * @author Gregory Morse
 */
public class A230255 extends FilterSequence {

  /** Construct the sequence. */
  public A230255() {
    super(1, new A006567(), n -> Functions.DIGIT_SUM.z(n).isProbablePrime());
  }
}
