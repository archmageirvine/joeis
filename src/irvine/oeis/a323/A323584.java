package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a300.A300275;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A323584 Second Moebius transform of A000219. Number of plane partitions of n whose multiset of rows is aperiodic and whose multiset of columns is also aperiodic.
 * @author Gregory Morse
 */
public class A323584 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A323584() {
    super(0, new A300275(), 0, Z.ONE);
  }
}
