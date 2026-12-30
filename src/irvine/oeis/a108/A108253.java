package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108253 Numbers k such that little googol + k is prime.
 * @author Gregory Morse
 */
public class A108253 extends A108251 {

  /** Construct the sequence. */
  public A108253() {
    super(Z.ONE.shiftLeft(100), false);
  }
}
