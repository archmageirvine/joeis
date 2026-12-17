package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324687 Starting at n, a(n) is the number of times we move away from zero from a positive position according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324687 extends WreckerBall {

  /** Construct the sequence. */
  public A324687() {
    super(Mode.POSITIVE_AWAY);
  }
}
