package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327376 BII-numbers of set-systems with vertex-connectivity 3.
 * @author Gregory Morse
 */
public class A327376 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327376() {
    super(Relation.ANY, s -> s.vertexConnectivity() == 3);
  }
}
