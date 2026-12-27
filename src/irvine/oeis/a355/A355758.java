package irvine.oeis.a355;

import irvine.oeis.FilterSequence;
import irvine.oeis.a027.A027750;

/**
 * A355758 Irregular triangle read by rows in which row n lists the divisors of n that are Fibonacci numbers.
 * @author Gregory Morse
 */
public class A355758 extends FilterSequence {

  /** Construct the sequence. */
  public A355758() {
    super(1, new A027750(), d -> d.square().multiply(5).add(4).isSquare() || d.square().multiply(5).subtract(4).isSquare());
  }
}
