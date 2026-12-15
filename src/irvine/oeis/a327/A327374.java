package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327374
 * @author Gregory Morse
 */
public class A327374 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327374() {
    super(Relation.ANY, s -> s.vertexConnectivity() == 2);
  }
}
