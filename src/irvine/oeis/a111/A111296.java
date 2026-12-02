package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.a087.A087559;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111296 Smallest prime of the form n*k + 1, where each k may be used in the sequence only once.
 * @author Gregory Morse
 */
public class A111296 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111296() {
    super(1, new A087559(), (n, v) -> Z.valueOf(n).multiply(v).add(1));
  }
}
