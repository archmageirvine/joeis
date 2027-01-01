package irvine.oeis.a255;

import irvine.math.z.Z;

/**
 * A255395 Number of distinct terms in row n of A255313.
 * @author Gregory Morse
 */
public class A255395 extends A255313 {

  @Override
  public Z next() {
    return Z.valueOf(distinctSums().cardinality());
  }
}
