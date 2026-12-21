package irvine.oeis.a098;

import irvine.math.z.Z;

/**
 * A098379 Maximum entry in the n-th row of the triangle A097883.
 * @author Gregory Morse
 */
public class A098379 extends A098376 {

  /** Construct the sequence. */
  public A098379() {
    super(Z::max);
  }
}
