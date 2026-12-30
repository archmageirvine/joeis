package irvine.oeis.a102;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102275 2-class number of Q(sqrt(-21p)) as p runs through primes in A102274.
 * @author Gregory Morse
 */
public class A102275 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102275() {
    super(1, new A102274(), p -> Z.valueOf(Long.lowestOneBit(LongUtils.classNumber(p.multiply(-21).longValueExact()))));
  }
}
