package irvine.oeis.a308;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308896 Walk a rook along the square spiral numbered 0, 1, 2, ... (cf. A274641); a(n) = mex of earlier values the rook can move to.
 * rook can move to.
 * @author Gregory Morse
 */
public class A308896 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A308896() {
    super(0, new A308897(), k -> k.add(-1));
  }
}
