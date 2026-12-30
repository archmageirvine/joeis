package irvine.oeis.a361;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A361534 Let h,i,j be the latest 3 terms in the sequence, starting with a(1)=1, a(2)=2, a(3)=3. Let R = rad(h*i*j), where rad is A007947, and let S be the smallest number of terms in U = {h,i,j} which are divisible by any prime p dividing R. Then, a(n) is the least novel multiple of the greatest such prime p.
 * @author Gregory Morse
 */
public class A361534 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A361534() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Map<Z, Integer> counts = new TreeMap<>();
    for (final Z t : new Z[] {h, i, j}) {
      for (final Z p : Jaguar.factor(t).toZArray()) {
        counts.merge(p, 1, Integer::sum);
      }
    }
    int min = 4;
    Z best = Z.ONE;
    for (final Map.Entry<Z, Integer> e : counts.entrySet()) {
      if (e.getValue() <= min) {
        min = e.getValue();
        best = e.getKey();
      }
    }
    return multiple(best);
  }
}
