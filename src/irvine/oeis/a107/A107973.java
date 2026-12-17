package irvine.oeis.a107;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107973 Numbers of the form a^2 + b for a= 21 to 40 and b= 20 to 1 step -1.
 * @author Georg Fischer
 */
public class A107973 extends FiniteSequence {

  private static TreeSet<Z> values() {
    final TreeSet<Z> res = new TreeSet<>();
    for (int a = 21; a <= 40; ++a) {
      res.add(Z.valueOf(a * a + 41 - a));
    }
    return res;
  }

  /** Construct the sequence. */
  public A107973() {
    super(1, FINITE, values());
  }
}
