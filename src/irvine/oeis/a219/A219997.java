package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a216.A216329;

/**
 * A219997 Decades whose prime pattern is same as the prime pattern in the previous decade, with at least one prime.
 * @author Gregory Morse
 */
public class A219997 extends A216329 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
