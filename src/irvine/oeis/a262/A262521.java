package irvine.oeis.a262;

import irvine.oeis.FilterPositionSequence;

/**
 * A262521 Numbers where A262520 takes a negative value; numbers n for which A155043(2n) &gt; A155043(2n + 1).
 * @author Gregory Morse
 */
public class A262521 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A262521() {
    super(1, 0, new A262520(), t -> t.signum() < 0);
  }
}
