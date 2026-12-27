package irvine.oeis.a212;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212152 Digits of one of the three 7-adic integers (-1)^(1/3).
 * @author Gregory Morse
 */
public class A212152 extends LambdaSequence {

  /** Construct the sequence. */
  public A212152() {
    super(0, HenselRoot.power(7, 1, Z.THREE, 3, Z.NEG_ONE, Z.ONE).digits(0));
  }
}
