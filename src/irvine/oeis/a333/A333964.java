package irvine.oeis.a333;

import irvine.oeis.a051.A051037;

/**
 * A333964 Numbers of the form 2^i * 6^j * 30^k * 210^m where i, j, k, m &gt;= 0.
 * @author Gregory Morse
 */
public class A333964 extends A051037 {

  /** Construct the sequence. */
  public A333964() {
    super(new int[] {2, 6, 30, 210});
  }
}
