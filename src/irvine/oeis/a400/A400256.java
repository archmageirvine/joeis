package irvine.oeis.a400;

import irvine.oeis.FilterPositionSequence;

/**
 * A400256 Numbers where the iteration of map k -&gt; A003415(k) leads to a prime (and thus to 1 and 0) in the shortest possible time, with the maximum exponent of k (A051903) decreasing by 1 on each iteration until a prime is encountered.
 * @author Gregory Morse
 */
public class A400256 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A400256() {
    super(1, 1, new A400257(), n -> n.signum() > 0);
  }
}
