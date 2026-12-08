package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324030 Digits of one of the two 5-adic integers sqrt(-6) that is related to A324028.
 * @author Gregory Morse
 */
public class A324030 extends LambdaSequence {

  /** Construct the sequence. */
  public A324030() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(3), 2, Z.valueOf(-6), Z.valueOf(1)).digits(0));
  }
}
