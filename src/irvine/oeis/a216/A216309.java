package irvine.oeis.a216;

import irvine.math.z.Z;

/**
 * A216309 The prime ending in 1 is the only prime in a decade.
 * @author Gregory Morse
 */
public class A216309 extends A216295 {

  @Override
  public Z next() {
    return super.next().multiply(10).add(1);
  }
}
