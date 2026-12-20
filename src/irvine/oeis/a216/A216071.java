package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.a085.A085692;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A216071 Brocard's problem: positive integers m such that m^2 = n! + 1 for some n.
 * @author Georg Fischer
 */
public class A216071 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A216071() {
    super(1, new A085692(), Z::sqrt);
  }
}
