package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnGeneratingPowerTriangle;

/**
 * A127126 Triangle, read by rows, where the g.f. of column k, C_k(x), is defined by the recurrence: C_k(x) = [ 1 + Sum_{n&gt;=k+1} C_n(x)*x^(n-k) ]^(k+1) for k&gt;=0.
 * Sum_{n&gt;=k+1} C_n(x)*x^(n-k) ]^(k+1) for k&gt;=0.
 * @author Gregory Morse
 */
public class A127126 extends ColumnGeneratingPowerTriangle {

  /** Construct the sequence. */
  public A127126() {
    super(true);
  }
}
