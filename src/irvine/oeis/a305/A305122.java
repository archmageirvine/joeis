package irvine.oeis.a305;

import irvine.oeis.a015.A015128;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A305122 G.f.: Sum_{k&gt;=1} x^(2*k)/(1+x^(2*k)) * Product_{k&gt;=1} (1+x^k)/(1-x^k).
 * @author Gregory Morse
 */
public class A305122 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A305122() {
    super(new A015128(), Kind.MULTIPLES, 2);
  }
}
