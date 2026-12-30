package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108254 Numbers k such that little googol - k is prime.
 * @author Gregory Morse
 */
public class A108254 extends A108251 {

  /** Construct the sequence. */
  public A108254() {
    super(Z.ONE.shiftLeft(100), true);
  }
}
