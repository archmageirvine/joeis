package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322091 Digits of one of the two 13-adic integers sqrt(-3).
 * @author Gregory Morse
 */
public class A322091 extends LambdaSequence {

  /** Construct the sequence. */
  public A322091() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(6), 2, Z.valueOf(-3), Z.valueOf(1)).digits(0));
  }
}
