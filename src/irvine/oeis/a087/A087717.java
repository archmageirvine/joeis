package irvine.oeis.a087;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087717 Start with x=n, then iterate the map x -&gt; A322982(x) with A322982(x)=2*x-1 if x is noncomposite, otherwise A322982(x) = A032742(x), the largest proper divisor of x. If this iteration leads to a fixed point then a(n) is the value of that fixed point. If the iteration leads to a cycle, a(n) is the smallest value in the cycle. If the iteration never becomes periodic then a(n)=0.
 * @author Sean A. Irvine
 */
public class A087717 extends Sequence1 {

  private long mN = 0;

  private Z f(final Z x) {
    if (!Predicates.COMPOSITE.is(x)) {
      return x.multiply2().subtract(1);
    } else {
      return x.divide(Functions.LPF.z(x));
    }
  }

  @Override
  public Z next() {
    ++mN;
    final Set<Z> seen = new HashSet<>();
    Z x = Z.valueOf(mN);
    while (seen.add(x)) {
      x = f(x);
    }
    // Cycle (or fixed-point) detected, now find the minimum
    final Z t = x;
    Z min = x;
    do {
      x = f(x);
      min = min.min(x);
    } while (!x.equals(t));
    return min;
  }
}
