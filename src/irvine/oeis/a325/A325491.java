package irvine.oeis.a325;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325491 Digits of one of the four 5-adic integers 6^(1/4) that is congruent to 3 mod 5.
 * @author Gregory Morse
 */
public class A325491 extends LambdaSequence {

  /** Construct the sequence. */
  public A325491() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(3), 4, Z.valueOf(6), Z.valueOf(1)).digits(0));
  }
}
