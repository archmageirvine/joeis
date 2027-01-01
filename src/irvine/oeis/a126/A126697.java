package irvine.oeis.a126;

import irvine.oeis.a123.A123090;

/**
 * A126697 a(0)=1. For n&gt;=1, a(n) = a(n-1) + (largest divisor of n which occurs among the earlier terms of the sequence).
 * @author Gregory Morse
 */
public class A126697 extends A123090 {

  /** Construct the sequence. */
  public A126697() {
    super(0, true);
  }
}
