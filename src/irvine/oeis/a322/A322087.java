package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322087 Digits of one of the two 13-adic integers sqrt(3).
 * @author Gregory Morse
 */
public class A322087 extends LambdaSequence {

  /** Construct the sequence. */
  public A322087() {
    super(0, HenselRoot.power(13, 1, Z.FOUR, 2, Z.THREE, Z.ONE).digits(0));
  }
}
