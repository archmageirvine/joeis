package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325429 a(n) is the least number not 3*a(m) or floor(3*a(m)/2) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325429 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325429() {
    super(1, n -> n.multiply(3), n -> n.multiply(3).divide2());
  }
}
