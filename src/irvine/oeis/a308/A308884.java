package irvine.oeis.a308;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308884 Follow along the squares in the square spiral (as in A274641); in each square write the smallest nonnegative number that a knight placed at that square cannot see.
 * nonnegative number that a knight placed at that square cannot see.
 * @author Gregory Morse
 */
public class A308884 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A308884() {
    super(0, new A308890(), k -> k.add(-1));
  }
}
