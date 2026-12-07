package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixColumnPowerTriangle;

/**
 * A113993 Triangle, read by rows, where column k equals column 0 of A113983^(k+1): T(n,k) = [A113983^(k+1)](n-k,0) for n&gt;=k&gt;=0.
 * for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A113993 extends UnitMatrixColumnPowerTriangle {

  /** Construct the sequence. */
  public A113993() {
    super(new A113983());
  }
}
