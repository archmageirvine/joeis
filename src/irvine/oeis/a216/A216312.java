package irvine.oeis.a216;

import irvine.math.z.Z;

/**
 * A216312 The prime ending in 9 is the only prime in a decade.
 * @author Gregory Morse
 */
public class A216312 extends A216298 {

  @Override
  public Z next() {
    return super.next().multiply(10).add(9);
  }
}
