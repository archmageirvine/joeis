package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A379797 In A377091, each block of consecutive terms of the same sign is followed by a jump of magnitude +-s^2 for some integer s&gt;0 to a term of the opposite sign; sequence lists the successive values of s.
 * some integer s&gt;0 to a term of the opposite sign; sequence lists the successive values of s.
 * @author Gregory Morse
 */
public class A379797 extends AbstractSequence {

  /** Construct the sequence. */
  public A379797() {
    super(1);
  }

  private final Sequence mA = new A377091();
  private Z mPrevious = mA.next();
  @Override
  public Z next() {
    while (true) {
      final Z value = mA.next();
      final Z prior = mPrevious;
      mPrevious = value;
      if (!prior.isZero() && prior.signum() != value.signum()) {
        return value.subtract(prior).abs().sqrt();
      }
    }
  }
}
