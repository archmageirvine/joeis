package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324083 One of the four successive approximations up to 13^n for the 13-adic integer 3^(1/4). This is the 10 (mod 13) case (except for n = 0).
 * 13) case (except for n = 0).
 * @author Gregory Morse
 */
public class A324083 extends LambdaSequence {

  /** Construct the sequence. */
  public A324083() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(10), 4, Z.valueOf(3), Z.valueOf(1)).approximants());
  }
}
