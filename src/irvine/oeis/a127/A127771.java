package irvine.oeis.a127;

import irvine.math.function.Functions;

/**
 * A127771 Inverse of number triangle A(n,k) = 1/Euler_phi(n+1) if k &lt;= n &lt;= 2k, 0 otherwise.
 * @author Gregory Morse
 */
public class A127771 extends A127749 {

  /** Construct the sequence. */
  public A127771() {
    super(n -> Functions.PHI.z(n + 1));
  }
}
