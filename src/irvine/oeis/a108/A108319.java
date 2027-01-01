package irvine.oeis.a108;

import irvine.oeis.a051.A051037;

/**
 * A108319 Numbers of the form (2^i)*(3^j)*(7^k), with i, j, k &gt;= 0.
 * @author Gregory Morse
 */
public class A108319 extends A051037 {

  /** Construct the sequence. */
  public A108319() {
    super(new int[] {2, 3, 7});
  }
}
