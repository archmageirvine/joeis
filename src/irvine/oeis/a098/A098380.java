package irvine.oeis.a098;

import irvine.math.z.Z;

/**
 * A098380 Minimum entry in the n-th row of the triangle A097883.
 * @author Gregory Morse
 */
public class A098380 extends A098376 {

  /** Construct the sequence. */
  public A098380() {
    super(Z::min);
  }
}
