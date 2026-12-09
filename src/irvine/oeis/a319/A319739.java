package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319739 The 10-adic integer cube root of one seventh (1/7), that is, satisfying 7 * x^3 == 1 (mod 10^(n+1)), for all n.
 * all n.
 * @author Gregory Morse
 */
public class A319739 extends LambdaSequence {

  /** Construct the sequence. */
  public A319739() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(7), 3, Z.valueOf(1), Z.valueOf(7)).digits(0));
  }
}
