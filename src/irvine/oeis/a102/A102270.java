package irvine.oeis.a102;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102270 2-class number of Q(sqrt(-21p)) as p runs through primes in A102269.
 * @author Gregory Morse
 */
public class A102270 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102270() {
    super(1, new A102269(), p -> Z.valueOf(Long.lowestOneBit(LongUtils.classNumber(p.multiply(-21).longValueExact()))));
  }
}
