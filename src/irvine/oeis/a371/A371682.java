package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.EqualSubstringCount;

/**
 * A371682 Number of binary strings of length n with more 001 than 000 substrings.
 * @author Gregory Morse
 */
public class A371682 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A371682() {
    super(0, "01", "001", "000");
  }

  @Override
  public Z next() {
    return nextGreater();
  }
}
