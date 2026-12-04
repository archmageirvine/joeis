package irvine.oeis.a123;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A123305 Triangle T, read by rows, where column k of T equals (k+1)*(column k of T^2) when shifted to have an initial '1'; i.e., T(n,k) = (k+1)*[T^2](n-1,k) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0.
 * initial '1'; i.e., T(n,k) = (k+1)*[T^2](n-1,k) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A123305 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A123305() {
    super(n -> 2, false, true);
  }
}
