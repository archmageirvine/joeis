package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnGeneratingPowerTriangle;

/**
 * A127082 Triangle, read by rows, where the g.f. of column k, C_k(x), is defined by the recursion: C_k(x) = ( 1 + Sum_{n&gt;=1} x^n*C_{n-1+k}(x) )^(k+1).
 * Sum_{n&gt;=1} x^n*C_{n-1+k}(x) )^(k+1).
 * @author Gregory Morse
 */
public class A127082 extends ColumnGeneratingPowerTriangle {

  /** Construct the sequence. */
  public A127082() {
    super(false);
  }
}
