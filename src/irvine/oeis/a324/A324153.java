package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324153 Digits of one of the four 13-adic integers 3^(1/4) that is congruent to 11 mod 13.
 * @author Gregory Morse
 */
public class A324153 extends LambdaSequence {

  /** Construct the sequence. */
  public A324153() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(11), 4, Z.valueOf(3), Z.valueOf(1)).digits(0));
  }
}
