package irvine.oeis.a255;

import irvine.math.z.Z;

/**
 * A255427 a(n) = product of distinct terms of row n in triangle A255313.
 * @author Gregory Morse
 */
public class A255427 extends A255313 {

  @Override
  public Z next() {
    return distinctSums().stream().mapToObj(Z::valueOf).reduce(Z.ONE, Z::multiply);
  }
}
