package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319263 The 10-adic integer z = ...57109377 satisfying z^7 + 1 = w, w^7 + 1 = x, x^7 + 1 = y, and y^7 + 1 = z.
 * @author Gregory Morse
 */
public class A319263 extends LambdaSequence {

  /** Construct the sequence. */
  public A319263() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(7), 7, 4).digits(0));
  }
}
