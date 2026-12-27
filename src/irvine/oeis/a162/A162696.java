package irvine.oeis.a162;

import java.util.ArrayDeque;
import java.util.Collections;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A162696 Trajectory of 1 under morphism taking n to sorted divisors of n+1.
 * @author Gregory Morse
 */
public class A162696 extends Sequence1 {

  private final ArrayDeque<Z> mQueue = new ArrayDeque<>();

  @Override
  public Z next() {
    if (mQueue.isEmpty()) {
      mQueue.add(Z.TWO);
      return Z.ONE;
    }
    final Z t = mQueue.remove();
    Collections.addAll(mQueue, Jaguar.factor(t.add(1)).divisorsSorted());
    return t;
  }
}
