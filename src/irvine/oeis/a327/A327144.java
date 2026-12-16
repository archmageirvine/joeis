package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A327144 Spanning edge-connectivity of the set-system with BII-number n.
 * @author Gregory Morse
 */
public class A327144 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327144() {
    super(s -> Z.valueOf(s.spanningConnectivity()));
  }
}
