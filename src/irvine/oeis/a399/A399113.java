package irvine.oeis.a399;

import irvine.oeis.a000.A000009;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A399113 G.f.: (Sum_{k&gt;=1} x^(3*k)/(1 + x^(3*k))) * Product_{k&gt;=1} (1 + x^k).
 * @author Gregory Morse
 */
public class A399113 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A399113() {
    super(new A000009(), Kind.MULTIPLES, 3);
  }
}
