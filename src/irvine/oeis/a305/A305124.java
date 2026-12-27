package irvine.oeis.a305;

import irvine.oeis.a015.A015128;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A305124 G.f.: Sum_{k&gt;=1} x^(2*k-1)/(1+x^(2*k-1)) * Product_{k&gt;=1} (1+x^k)/(1-x^k).
 * @author Gregory Morse
 */
public class A305124 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A305124() {
    super(new A015128(), Kind.ODD, 1);
  }
}
