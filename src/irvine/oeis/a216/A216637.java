package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.a000.A000002;

/**
 * A216637 Kolakoski sequence by 3-words.
 * @author Gregory Morse
 */
public class A216637 extends A000002 {

  @Override
  public Z next() {
    return super.next().multiply(4).add(super.next().multiply2()).add(super.next()).subtract(7);
  }
}
