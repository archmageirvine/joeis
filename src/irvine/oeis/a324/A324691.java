package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324691 List of all starting positions for which all moves away from zero occur at negative positions, and at least one such move occurs, according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324691 extends WreckerBall {

  /** Construct the sequence. */
  public A324691() {
    super(Mode.ONLY_NEGATIVE_AWAY);
  }
}
