package irvine.oeis.a104;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A104041 Triangular matrix T, read by rows, such that column k is equal (in absolute value) to row (k-1) in the matrix inverse T^-1 (with extrapolated zeros) for k&gt;0, with T(n,n)=1 (n&gt;=0) and T(n,n-1)=-n (n&gt;=1).
 * matrix inverse T^-1 (with extrapolated zeros) for k&gt;0, with T(n,n)=1 (n&gt;=0) and T(n,n-1)=-n (n&gt;=1).
 * @author Gregory Morse
 */
public class A104041 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A104041() {
    super(0, "1,-1,1", "1,0,0,0,2,-1");
  }
}
