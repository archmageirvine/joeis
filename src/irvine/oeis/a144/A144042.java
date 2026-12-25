package irvine.oeis.a144;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.transform.IteratedEulerShift;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A144042 Square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals, with A(1,k)=1 and sequence a_k of column k shifts left when Euler transform applied k times.
 * @author Gregory Morse
 */
public class A144042 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A144042() {
    super(1, 1, 1, -1);
  }

  private final Map<Integer, DirectSequence> mColumns = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.computeIfAbsent(k, j -> DirectSequence.create(new IteratedEulerShift(j))).a(n);
  }
}
