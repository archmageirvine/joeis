package irvine.oeis.a127;

import irvine.math.function.Functions;

/**
 * A127767 Inverse of number triangle A(n,k) = 1/C(n) if k &lt;= n &lt;= 2k, 0 otherwise, where C(n) = A000108(n).
 * @author Gregory Morse
 */
public class A127767 extends A127749 {

  /** Construct the sequence. */
  public A127767() {
    super(n -> Functions.CATALAN.z(n));
  }
}
