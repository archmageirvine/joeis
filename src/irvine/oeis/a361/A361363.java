package irvine.oeis.a361;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a259.A259850;

/**
 * A361363 Primitive terms of A259850.
 * @author Gregory Morse
 */
public class A361363 extends A259850 {

  private final Set<Z> mSeen = new HashSet<>();

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (!mSeen.add(Functions.RAD.z(n)));
    return n;
  }
}
