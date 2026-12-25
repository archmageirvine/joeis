package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.gf.InverseExponentialMoments;

/**
 * A137435 Acyclic 3-multidigraphs on n nodes.
 * @author Gregory Morse
 */
public class A137435 extends InverseExponentialMoments {

  /** Construct the sequence. */
  public A137435() {
    super(k -> Z.FOUR.pow(k), false);
  }
}
