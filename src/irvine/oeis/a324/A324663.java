package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324663 Starting at n, a(n) is the number of moves made away from zero according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away from zero instead.
 * @author Gregory Morse
 */
public class A324663 extends WreckerBall {

  /** Construct the sequence. */
  public A324663() {
    super(Mode.AWAY);
  }
}
