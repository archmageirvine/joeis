package irvine.oeis.a191;

import irvine.oeis.a182.A182907;

/**
 * A191516 Irregular triangle read by rows: a(n,k) is the number of edges with degree k (k&gt;=1) in the rooted tree with Matula-Goebel number n (n&gt;=3).
 * @author Gregory Morse
 */
public class A191516 extends A182907 {

  /** Construct the sequence. */
  public A191516() {
    super(3, t -> histogram(1, t.nodes().skip(1).mapToInt(v -> v.degree() + v.parent().degree() - 2)));
  }
}
