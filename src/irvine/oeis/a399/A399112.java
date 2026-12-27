package irvine.oeis.a399;

import irvine.oeis.a000.A000041;
import irvine.oeis.gf.LambertPartitionConvolution;

/**
 * A399112 G.f.: (Sum_{k&gt;=1} x^(4*k)/(1 + x^(4*k))) / Product_{k&gt;=1} (1 - x^k).
 * @author Gregory Morse
 */
public class A399112 extends LambertPartitionConvolution {

  /** Construct the sequence. */
  public A399112() {
    super(new A000041(), Kind.MULTIPLES, 4);
  }
}
