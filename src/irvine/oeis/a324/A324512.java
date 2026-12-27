package irvine.oeis.a324;

import irvine.math.z.Z;

/**
 * A324512 Number of aperiodic n-gons.
 * @author Gregory Morse
 */
public class A324512 extends A324513 {

  /** Construct the sequence. */
  public A324512() {
    super();
  }

  @Override
  public Z next() {
    return super.next().multiply(mN);
  }
}
