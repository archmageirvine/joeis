package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.base.BinarySubsequences;

/**
 * A332030 a(n) is the product of the distinct positive numbers whose binary digits appear in order, but not necessarily as consecutive digits, in the binary representation of n.
 * @author Gregory Morse
 */
public class A332030 extends BinarySubsequences {

  /** Construct the sequence. */
  public A332030() {
    super(0, s -> s.stream().reduce(Z.ONE, Z::multiply));
  }
}
