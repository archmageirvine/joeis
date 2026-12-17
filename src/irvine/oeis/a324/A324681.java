package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324681 Starting at n, a(n) is the sign of the closest nonzero position to zero visited according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away. In the cases of a tie or n=0, we set a(n)=0.
 * @author Gregory Morse
 */
public class A324681 extends WreckerBall {

  /** Construct the sequence. */
  public A324681() {
    super(Mode.NEAREST_SIGN);
  }
}
