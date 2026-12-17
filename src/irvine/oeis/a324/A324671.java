package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324671 Starting at n, a(n) is the distance from zero of the farthest point visited according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away from zero instead.
 * @author Gregory Morse
 */
public class A324671 extends WreckerBall {

  /** Construct the sequence. */
  public A324671() {
    super(Mode.FARTHEST);
  }
}
