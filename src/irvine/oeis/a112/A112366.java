package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112366 Sum_{k=1..n} k*a(k) is a Fibonacci number. a(n) = A112365(n)/n.
 * @author Gregory Morse
 */
public class A112366 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112366() {
    super(1, new A112365(), (n, v) -> v.divide(n));
  }
}
