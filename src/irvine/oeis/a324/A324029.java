package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324029 Digits of one of the two 5-adic integers sqrt(-6) that is related to A324027.
 * @author Gregory Morse
 */
public class A324029 extends LambdaSequence {

  /** Construct the sequence. */
  public A324029() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(2), 2, Z.valueOf(-6), Z.valueOf(1)).digits(0));
  }
}
