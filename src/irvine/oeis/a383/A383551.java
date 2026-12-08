package irvine.oeis.a383;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A383551 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) is the number of lattice paths from (0,0) to (n,k) using steps (1,0),(0,1),(3,3).
 * lattice paths from (0,0) to (n,k) using steps (1,0),(0,1),(3,3).
 * @author Gregory Morse
 */
public class A383551 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A383551() {
    super(0, "1", "1,-1,-1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,-1,0,0,0");
  }
}
