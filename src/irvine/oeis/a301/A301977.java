package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.base.BinarySubsequences;

/**
 * A301977 a(n) is the number of distinct positive numbers whose binary digits appear in order but not necessarily as consecutive digits in the binary representation of n.
 * @author Gregory Morse
 */
public class A301977 extends BinarySubsequences {

  /** Construct the sequence. */
  public A301977() {
    super(1, s -> Z.valueOf(s.size()));
  }
}
