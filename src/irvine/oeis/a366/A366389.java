package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.a057.A057889;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366389 Variant of bijective bit-reverse of n (A057889) for which it holds that a(n) == n (mod 3).
 * @author Gregory Morse
 */
public class A366389 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366389() {
    super(0, new A057889(), (n, v) -> v.mod(Z.THREE).intValue() == n % 3 ? v
      : ((v.getLowestSetBit() & 1) == 0 ? v.multiply2() : v.divide2()));
  }
}
