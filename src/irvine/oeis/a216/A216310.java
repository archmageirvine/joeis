package irvine.oeis.a216;

import irvine.math.z.Z;

/**
 * A216310 The prime ending in 3 is the only prime in a decade.
 * @author Gregory Morse
 */
public class A216310 extends A216296 {

  @Override
  public Z next() {
    return super.next().multiply(10).add(3);
  }
}
