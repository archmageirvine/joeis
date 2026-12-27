package irvine.oeis.a090;

import irvine.math.z.Z;

/**
 * A090833 Numbers n such that 6n+5, 6n+11, 6n+17, 6n+23 are consecutive primes or 6n+1, 6n+7, 6n+13, 6n+19 are consecutive primes.
 * @author Gregory Morse
 */
public class A090833 extends A090832 {

  /** Construct the sequence. */
  public A090833() {
    super(0, false);
  }

  @Override
  public Z next() {
    return super.next().divide(6);
  }
}
