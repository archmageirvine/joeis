package irvine.oeis.a135;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002858;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A135737 Ulam type (1-additive) sequences u[1]=2, u[2]=2n+1, u[k+1] is least unique sum u[i]+u[j]&gt;u[k], 1&lt;=i&lt;j&lt;=k; formatted as a table and read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A135737 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A135737() {
    super(1, 1, 1, 1);
  }

  private final Map<Integer, DirectSequence> mColumns = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.computeIfAbsent(k, j -> DirectSequence.create(new A002858() {
      @Override
      protected Z a1() {
        return Z.TWO;
      }

      @Override
      protected Z a2() {
        return Z.valueOf(2L * j + 1);
      }
    })).a(n);
  }
}
