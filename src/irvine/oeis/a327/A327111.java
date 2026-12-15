package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327111
 * @author Gregory Morse
 */
public class A327111 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327111() {
    super(Relation.ANY, s -> s.spanningConnectivity() == 1);
  }
}
