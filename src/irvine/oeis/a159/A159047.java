package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000217;

/**
 * A159047 Primes which are triangular numbers plus 3.
 * @author Gregory Morse
 */
public class A159047 extends Sequence1 {

  private final A000217 mTriangular = new A000217();

  @Override
  public Z next() {
    while (true) {
      final Z p = mTriangular.next().add(3);
      if (p.isProbablePrime()) {
        return p;
      }
    }
  }
}
