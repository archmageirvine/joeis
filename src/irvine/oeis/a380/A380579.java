package irvine.oeis.a380;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A380579 Triangle read by rows in which row n lists n successive integers in descending order starting with the n-th positive integer not divisible by 3, with n &gt;= 1 and 1 &lt;= k &lt;= n.
 * n-th positive integer not divisible by 3, with n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A380579 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A380579() {
    super(0, "1,1,0,1,1,0,0,-1,-2,0,0,0,-1,0,0", "1,-1,-1,-1,1,-1,1,1,1,1,0,-1,1,-1,0,0,0,-1,-1,0,0,0,0,0,1,0,0,0");
    setOffset(1);
  }
}
