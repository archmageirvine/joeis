package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324690 List of all starting positions for which all moves away from zero, if any, occur at negative positions, according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324690 extends WreckerBall {

  /** Construct the sequence. */
  public A324690() {
    super(Mode.NO_POSITIVE_AWAY);
  }
}
