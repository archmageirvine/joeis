package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325419 a(n) is the least number not 2*a(m)+1 or 3*a(m) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325419 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325419() {
    super(1, n -> n.multiply2().add(1), n -> n.multiply(3));
  }
}
