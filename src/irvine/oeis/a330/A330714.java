package irvine.oeis.a330;

import irvine.oeis.a131.A131851;
import irvine.oeis.a131.A131852;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A330714 For any n &gt;= 0 with binary expansion Sum_{k=0..w} b_k * 2^k, let h(n) = Sum_{k=0..w} b_k * i^k (where i denotes the imaginary unit); a(n) is the square of the modulus of h(n).
 * @author Gregory Morse
 */
public class A330714 extends PairTransformSequence {

  /** Construct the sequence. */
  public A330714() {
    super(0, new A131851(), new A131852(), (n, u, v) -> u.square().add(v.square()));
  }
}
