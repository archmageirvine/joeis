package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.BinarySubstrings;

/**
 * A356148 a(n) is the number of positive integers whose binary expansion appears as a substring in the binary expansion of n or its complement.
 * @author Gregory Morse
 */
public class A356148 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    return Z.valueOf(BinarySubstrings.withComplement(++mN).size());
  }
}
