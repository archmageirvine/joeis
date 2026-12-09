package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324028 One of the two successive approximations up to 5^n for the 5-adic integer sqrt(-6). This is the 3 (mod 5) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A324028 extends LambdaSequence {

  /** Construct the sequence. */
  public A324028() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(3), 2, Z.valueOf(-6), Z.valueOf(1)).approximants());
  }
}
