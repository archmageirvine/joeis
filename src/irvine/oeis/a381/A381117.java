package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A381117 Lengths of runs of consecutive primes in A381019.
 * @author Gregory Morse
 */
public class A381117 extends AbstractSequence {

  /** Construct the sequence. */
  public A381117() {
    super(1);
  }

  private final A381019 mA = new A381019();
  @Override
  public Z next() {
    while (mA.next().isOne() || mA.composite()) {
      // Skip until the next nonempty prime run.
    }
    Z count = Z.ONE;
    mA.next();
    while (!mA.composite()) {
      count = count.add(1);
      mA.next();
    }
    return count;
  }
}
