package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319740 The 10-adic integer cube root of one eleventh (1/11), that is, satisfying 11 * x^3 == 1 (mod 10^n), for all n.
 * all n.
 * @author Gregory Morse
 */
public class A319740 extends LambdaSequence {

  /** Construct the sequence. */
  public A319740() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(1), 3, Z.valueOf(1), Z.valueOf(11)).digits(1));
  }
}
