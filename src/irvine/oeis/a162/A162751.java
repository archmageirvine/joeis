package irvine.oeis.a162;

import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A162751 Write down in binary the n-th positive (odd) integer that is a palindrome in base 2. Take only the leftmost half of the digits (including the middle digit if there are an odd number of digits). a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A162751 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A162751() {
    super(1, new A006995().skip(), k -> k.shiftRight(k.bitLength() / 2));
  }
}
