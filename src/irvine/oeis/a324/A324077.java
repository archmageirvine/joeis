package irvine.oeis.a324;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324077 One of the four successive approximations up to 13^n for the 13-adic integer 3^(1/4). This is the 2 (mod 13) case (except for n = 0).
 * 13) case (except for n = 0).
 * @author Gregory Morse
 */
public class A324077 extends LambdaSequence {

  /** Construct the sequence. */
  public A324077() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(2), 4, Z.valueOf(3), Z.valueOf(1)).approximants());
  }
}
