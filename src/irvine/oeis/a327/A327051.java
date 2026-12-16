package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A327051 Vertex-connectivity of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A327051 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327051() {
    super(s -> Z.valueOf(s.vertexConnectivity()));
  }
}
