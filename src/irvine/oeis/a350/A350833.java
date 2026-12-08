package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;

/**
 * A350833 Run lengths of even terms in A350877 (half if even, add next prime if odd).
 * @author Gregory Morse
 */
public class A350833 extends DifferenceSequence {

  /** Construct the sequence. */
  public A350833() {
    super(1, new A350616());
  }

  @Override
  public Z next() {
    return super.next().subtract(1);
  }
}
