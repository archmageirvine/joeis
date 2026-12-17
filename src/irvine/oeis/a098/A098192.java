package irvine.oeis.a098;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A098192 Terms in a specific cycle of length 29 of the map x-&gt;A098189(x).
 * @author Georg Fischer
 */
public class A098192 extends FiniteSequence {

  /**
   * Construct the sorted cycle containing the given member.
   * @param start a cycle member
   */
  protected A098192(final long start) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> cycle = new TreeSet<>();
    Z n = Z.valueOf(start);
    while (cycle.add(n)) {
      n = Functions.USIGMA1.z(n).subtract(Functions.PHI.z(n));
    }
    cycle.forEach(this::add);
  }

  /** Construct the sequence. */
  public A098192() {
    this(2206);
  }
}
