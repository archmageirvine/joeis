package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175471 Numbers n such that n^2 contains no digit less than 5.
 * @author Gregory Morse
 */
public class A175471 extends FilterSequence {

  /** Construct the sequence. */
  public A175471() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_MIN.z(10, n.pow(2)).compareTo(Z.valueOf(4)) > 0);
  }
}
