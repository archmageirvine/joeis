package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175298 Smallest number &gt;=n whose binary representation is palindromic and has a 1 whenever the binary representation of n has a 1.
 * @author Gregory Morse
 */
public class A175298 extends LambdaSequence {

  /** Construct the sequence. */
  public A175298() {
    super(0, n -> Z.valueOf(n).or(Functions.REVERSE.z(2, n)));
  }
}
