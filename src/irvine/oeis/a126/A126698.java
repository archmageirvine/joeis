package irvine.oeis.a126;

import irvine.oeis.a123.A123090;

/**
 * A126698 a(0)=1. For n&gt;=1, a(n) = a(n-1) + (largest divisor of n which does not occur among the earlier terms of the sequence); or a(n) = a(n-1) if every divisor of n occurs among the earlier terms of the sequence.
 * @author Gregory Morse
 */
public class A126698 extends A123090 {

  /** Construct the sequence. */
  public A126698() {
    super(0, false);
  }
}
