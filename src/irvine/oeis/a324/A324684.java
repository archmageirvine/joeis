package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324684 Starting at n, a(n) is the number of times we move from a positive spot to a spot we have already visited according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324684 extends WreckerBall {

  /** Construct the sequence. */
  public A324684() {
    super(Mode.POSITIVE_REPEAT);
  }
}
