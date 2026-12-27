package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A323585 Third Moebius transform of A000219. Number of plane partitions of n whose multiset of rows is aperiodic and whose multiset of columns is also aperiodic and whose parts are relatively prime.
 * @author Gregory Morse
 */
public class A323585 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A323585() {
    super(0, new A323584(), 1, Z.ONE);
  }
}
