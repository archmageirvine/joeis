package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.a323.A323774;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A383093 Number of integer partitions of n that can be partitioned into constant blocks with a common sum.
 * @author Gregory Morse
 */
public class A383093 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A383093() {
    super(0, new A323774(), 1, Z.ONE);
  }
}
