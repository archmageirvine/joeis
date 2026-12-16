package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326751 BII-numbers of blobs.
 * @author Gregory Morse
 */
public class A326751 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326751() {
    super(Relation.ANTICHAIN, s -> s.connected() && (s.size() <= 1 || s.vertexConnectivity() >= 2));
  }
}
