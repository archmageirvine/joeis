package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322157 The successive approximations up to 5^n for 5-adic integer 7^(1/5).
 * @author Gregory Morse
 */
public class A322157 extends LambdaSequence {

  /** Construct the sequence. */
  public A322157() {
    super(0, HenselRoot.power(5, 2, Z.valueOf(22), 5, Z.valueOf(7), Z.valueOf(1)).approximants());
  }
}
