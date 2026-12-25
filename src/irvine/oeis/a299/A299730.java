package irvine.oeis.a299;

import irvine.oeis.a222.A222656;

/**
 * A299730 Irregular triangle read by rows:  T(n,k) is the number of partitions of 3*n having exactly k prime parts; n &gt;= 0, 0 &lt;= k &lt;= floor( 3*n / 2 ).
 * @author Gregory Morse
 */
public class A299730 extends A222656 {
  /** Construct the sequence. */
  public A299730() {
    super(3);
  }
}
