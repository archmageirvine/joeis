package irvine.oeis.a324;

import irvine.oeis.WreckerBall;

/**
 * A324685 Starting at n, a(n) is the difference of the number of times we revisit spots coming from positive spots and the number of times we revisit spots coming from negative spots according to the following rules. On the k-th step (k=1,2,3,...) move a distance of k in the direction of zero. If the number landed on has been landed on before, move a distance of k away.
 * @author Gregory Morse
 */
public class A324685 extends WreckerBall {

  /** Construct the sequence. */
  public A324685() {
    super(Mode.REPEAT_BALANCE);
  }
}
