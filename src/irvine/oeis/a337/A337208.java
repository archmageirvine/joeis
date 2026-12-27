package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A337208 Indices m of repunits R_m that are Colombian (or self) numbers.
 * @author Gregory Morse
 */
public class A337208 extends ComplementSequence {

  /** Construct the sequence. */
  public A337208() {
    super(1, Z.ONE, new A337139());
  }
}
