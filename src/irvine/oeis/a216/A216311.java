package irvine.oeis.a216;

import irvine.math.z.Z;

/**
 * A216311 The prime ending in 7 is the only prime in a decade.
 * @author Gregory Morse
 */
public class A216311 extends A216297 {

  @Override
  public Z next() {
    return super.next().multiply(10).add(7);
  }
}
