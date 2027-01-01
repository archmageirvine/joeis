package irvine.oeis.a224;

import irvine.oeis.a210.A210516;

/**
 * A224360 Triangle read by rows: T(n,k) = -1 + length of the Collatz sequence of -(n-k)/(2k+1) for n &gt;= 1 and k &gt;= 0.
 * @author Gregory Morse
 */
public class A224360 extends A210516 {

  /** Construct the sequence. */
  public A224360() {
    super(-1);
  }
}
