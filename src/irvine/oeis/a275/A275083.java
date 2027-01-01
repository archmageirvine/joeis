package irvine.oeis.a275;

import irvine.math.z.Z;

/**
 * A275083 Positive integers congruent to 0 or 1 modulo 4 that cannot be written as x^3 + y^2 + z^2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A275083 extends A275168 {

  /** Construct the sequence. */
  public A275083() {
    super(1);
  }

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.testBit(1));
    return t;
  }
}
