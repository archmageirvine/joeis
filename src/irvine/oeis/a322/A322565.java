package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322565 Digits of one of the two 17-adic integers sqrt(-2) that is related to A322563.
 * @author Gregory Morse
 */
public class A322565 extends LambdaSequence {

  /** Construct the sequence. */
  public A322565() {
    super(0, HenselRoot.power(17, 1, Z.valueOf(7), 2, Z.valueOf(-2), Z.valueOf(1)).digits(0));
  }
}
