package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324689 List of all starting positions for which no position is revisited according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324689 extends WreckerBall {

  /** Construct the sequence. */
  public A324689() {
    super(Mode.NO_REPEAT);
  }
}
