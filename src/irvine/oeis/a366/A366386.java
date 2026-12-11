package irvine.oeis.a366;

import irvine.oeis.a196.A196050;
import irvine.oeis.a324.A324923;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A366386 Excess of n when n is factored into factors q(i) = prime(i)/i: a(n) = A196050(n) - A324923(n).
 * @author Gregory Morse
 */
public class A366386 extends PairTransformSequence {

  /** Construct the sequence. */
  public A366386() {
    super(1, new A196050(), new A324923(), (n, u, v) -> u.subtract(v));
  }
}
