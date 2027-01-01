package irvine.oeis.a127;

import irvine.math.z.Z;

/**
 * A127803 Inverse of number triangle A(n,k) = 1/(2*2^n-1) if k &lt;= n &lt;= 2k, 0 otherwise.
 * @author Gregory Morse
 */
public class A127803 extends A127749 {

  /** Construct the sequence. */
  public A127803() {
    super(n -> Z.ONE.shiftLeft(n + 1).subtract(1));
  }
}
