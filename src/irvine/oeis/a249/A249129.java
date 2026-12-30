package irvine.oeis.a249;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A249129 Lexicographically earliest sequence of distinct nonnegative integers such that a(2n) = a(n) + a(n+1) for all n &gt;= 0.
 * @author Gregory Morse
 */
public class A249129 extends MexSequence {

  /** Construct the sequence. */
  public A249129() {
    this(new HashSet<>());
  }

  private A249129(final Set<Z> reserved) {
    super(0, (s, n) -> {
      // Adjacent terms already force the value at a later even index.
      final Z t = (n & 1) == 0 ? s.a(n / 2).add(s.a(n / 2 + 1)) : s.mex(k -> !reserved.contains(k));
      reserved.remove(t);
      reserved.add(s.previous().add(t));
      return t;
    }, "1, 0, 2");
  }
}
