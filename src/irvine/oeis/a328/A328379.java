package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.base.BinarySubsequences;

/**
 * A328379 a(n) is the sum of the distinct numbers whose binary digits appear in order but not necessarily as consecutive digits in the binary representation of n.
 * @author Gregory Morse
 */
public class A328379 extends BinarySubsequences {

  /** Construct the sequence. */
  public A328379() {
    super(0, s -> s.stream().reduce(Z.ZERO, Z::add));
  }
}
