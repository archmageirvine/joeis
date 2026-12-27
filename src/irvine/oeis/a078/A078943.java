package irvine.oeis.a078;

import java.util.LinkedHashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078943 a(1)=1; a(n+1) is either a(n)-n or a(n)+n, where we choose the smallest positive integer that's not among the values a(1), ..., a(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078943 extends FiniteSequence {

  private static Set<Z> walk() {
    final Set<Z> seen = new LinkedHashSet<>();
    Z t = Z.ONE;
    while (seen.add(t)) {
      final Z back = t.subtract(seen.size());
      t = back.signum() > 0 && !seen.contains(back) ? back : t.add(seen.size());
    }
    return seen;
  }

  /** Construct the sequence. */
  public A078943() {
    super(1, FINITE, walk());
  }
}
