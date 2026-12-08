package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322566 Digits of one of the two 17-adic integers sqrt(-2) that is related to A322564.
 * @author Gregory Morse
 */
public class A322566 extends LambdaSequence {

  /** Construct the sequence. */
  public A322566() {
    super(0, HenselRoot.power(17, 1, Z.valueOf(10), 2, Z.valueOf(-2), Z.valueOf(1)).digits(0));
  }
}
