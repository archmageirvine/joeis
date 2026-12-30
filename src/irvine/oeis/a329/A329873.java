package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.base.BinarySubsequences;

/**
 * A329873 a(n) is the number of distinct prime numbers whose binary digits appear in order but not necessarily as consecutive digits in the binary representation of n.
 * @author Gregory Morse
 */
public class A329873 extends BinarySubsequences {

  /** Construct the sequence. */
  public A329873() {
    super(0, s -> Z.valueOf(s.stream().filter(Z::isProbablePrime).count()));
  }
}
