package irvine.oeis.a138;

import irvine.oeis.PartialSumSequence;

/**
 * A138529 a(n) = Sum_{k=1..n} A138528(k).
 * @author Gregory Morse
 */
public class A138529 extends PartialSumSequence {

  /** Construct the sequence. */
  public A138529() {
    super(1, new A138528());
  }
}
