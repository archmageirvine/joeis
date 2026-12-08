package irvine.oeis.a271;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A271224 Digits of one of the two 3-adic integers sqrt(-2). Here the sequence with first digit 2.
 * @author Gregory Morse
 */
public class A271224 extends LambdaSequence {

  /** Construct the sequence. */
  public A271224() {
    super(0, HenselRoot.power(3, 1, Z.valueOf(2), 2, Z.valueOf(-2), Z.valueOf(1)).digits(0));
  }
}
