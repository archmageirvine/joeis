package irvine.oeis.a183;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.recur.KSumUlam;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A183534 Square array of generalized Ulam numbers U(n,k), n&gt;=1, k&gt;=2, read by antidiagonals: U(n,k) = n if n&lt;=k; for n&gt;k, U(n,k) = least number &gt; U(n-1,k) which is a unique sum of k distinct terms U(i,k) with i&lt;n.
 * @author Gregory Morse
 */
public class A183534 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A183534() {
    super(1, 1, 2, -1);
  }

  private final Map<Integer, DirectSequence> mColumns = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.computeIfAbsent(k, j -> DirectSequence.create(new KSumUlam(j))).a(n);
  }
}
