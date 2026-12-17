package irvine.oeis.a238;

import irvine.oeis.a182.A182907;

/**
 * A238417 Irregular triangle read by rows: T(n,k) is the number of edges having imbalance k in the rooted tree with Matula number n (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A238417 extends A182907 {

  /** Construct the sequence. */
  public A238417() {
    super(2, t -> histogram(0, t.nodes().skip(1).mapToInt(v -> Math.abs(v.degree() - v.parent().degree()))));
  }
}
