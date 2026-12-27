package irvine.oeis.a305;

import irvine.oeis.a000.A000041;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A305123 G.f.: Sum_{k&gt;=1} x^(2*k-1)/(1+x^(2*k-1)) * Product_{k&gt;=1} 1/(1-x^k).
 * @author Gregory Morse
 */
public class A305123 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A305123() {
    super(new A000041(), Kind.ODD, 1);
  }
}
