package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324672 Starting at n, a(n) is the sign of the farthest point from zero visited according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away. In case of a tie, a(n)=0.
 * @author Gregory Morse
 */
public class A324672 extends WreckerBall {

  /** Construct the sequence. */
  public A324672() {
    super(Mode.FARTHEST_SIGN);
  }
}
