package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324686 Starting at n, a(n) is the number of times we move away from zero from a negative position according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324686 extends WreckerBall {

  /** Construct the sequence. */
  public A324686() {
    super(Mode.NEGATIVE_AWAY);
  }
}
