package irvine.oeis.a399;

import irvine.oeis.a000.A000009;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A399114 G.f.: (Sum_{k&gt;=1} x^(4*k)/(1 + x^(4*k))) * Product_{k&gt;=1} (1 + x^k).
 * @author Gregory Morse
 */
public class A399114 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A399114() {
    super(new A000009(), Kind.MULTIPLES, 4);
  }
}
