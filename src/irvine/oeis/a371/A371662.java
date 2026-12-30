package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.EqualSubstringCount;

/**
 * A371662 Number of binary strings of length n with more 000 than 001 substrings.
 * @author Gregory Morse
 */
public class A371662 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A371662() {
    super(0, "01", "000", "001");
  }

  @Override
  public Z next() {
    return nextGreater();
  }
}
