package irvine.oeis.a286;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286838 Digits of one of the two 13-adic integers sqrt(-1) (digits 0, 1, ... , 9, 10, 11, 12 are used instead of 0, 1, ... , 9, A, B, C).
 * 0, 1, ... , 9, A, B, C).
 * @author Gregory Morse
 */
public class A286838 extends LambdaSequence {

  /** Construct the sequence. */
  public A286838() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(5), 2, Z.valueOf(-1), Z.valueOf(1)).digits(0));
  }
}
