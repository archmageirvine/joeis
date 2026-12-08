package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322169 Digits of the 5-adic integer 7^(1/5).
 * @author Gregory Morse
 */
public class A322169 extends LambdaSequence {

  /** Construct the sequence. */
  public A322169() {
    super(0, HenselRoot.power(5, 2, Z.valueOf(22), 5, Z.valueOf(7), Z.valueOf(1)).digits(0));
  }
}
