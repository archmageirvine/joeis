package irvine.oeis.a367;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367768 Numbers k such that MMK(k) = MMK(i) for some i &lt; k, where MMK is multiset multiplicity kernel A367580.
 * @author Gregory Morse
 */
public class A367768 extends FilterPositionSequence {

  private A367768(final Set<Z> seen) {
    super(1, 1, new A367580(), v -> !seen.add(v));
  }

  /** Construct the sequence. */
  public A367768() {
    this(new HashSet<>());
  }
}
