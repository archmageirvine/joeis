package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324664 Starting at n, a(n) is the smallest distance from zero for which the next move is a step away from zero, or zero if no such move is ever made, according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away from zero instead.
 * @author Gregory Morse
 */
public class A324664 extends WreckerBall {

  /** Construct the sequence. */
  public A324664() {
    super(Mode.NEAREST_AWAY);
  }
}
